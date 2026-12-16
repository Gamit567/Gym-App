package GYM.Backend.Service;

import GYM.Backend.Entites.User;
import GYM.Backend.Repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User sign_up(String name,String surname, int age, String username,String password){
        /**
         * encrypting password before saving
         */
        User user = new User(name,surname,age,username,passwordEncoder.encode(password));
        /**
         * saving the user to the database
         */
        return userRepository.save(user);

    }

    public User findUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public User authenticate(String username, String rawPassword) {
        /**
         * attempts to find the username
         * if found it compares both the entered password
         * and the hashed version
         * if it passes it returns the account
         */
        User newlogin = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("username not found"));

        if (!passwordEncoder.matches(rawPassword, newlogin.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return newlogin;
    }
}
