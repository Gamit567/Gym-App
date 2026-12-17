package GYM.Backend.Service;

import GYM.Backend.Entites.User;
import GYM.Backend.Repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        if (userRepository.findByUsername(username).isPresent()){
            throw new RuntimeException(("username already exists"));
        }

        User user = new User(name, surname, age, username, passwordEncoder.encode(password));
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

    /**
     * random change functions to change items such as age or username or password
     */
    @Transactional
    public User changeName(String name, long id){
        User user = findUserById(id);
        user.setName(name);
        userRepository.save(user);
        return user;
    }
    @Transactional
    public User changeSurname(String Surname, long id){
        User user = findUserById(id);
        user.setSurname(Surname);
        userRepository.save(user);
        return user;
    }
    @Transactional
    public User changeAge(int age, long id){
        User user = findUserById(id);
        user.setAge(age);
        userRepository.save(user);
        return user;
    }
    @Transactional
    public User changeUsername(String username, long id){
        User user = findUserById(id);
        user.setUsername(username);
        userRepository.save(user);
        return user;
    }
    @Transactional
    public User changePassword(String password, long id){
        User user = findUserById(id);
        user.setPassword(passwordEncoder.encode(password));
        userRepository.save(user);
        return user;
    }


}
