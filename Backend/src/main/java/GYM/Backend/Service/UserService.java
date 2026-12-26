package GYM.Backend.Service;

import GYM.Backend.Entites.Membership;
import GYM.Backend.Entites.User;
import GYM.Backend.Enum.MembershipTypeEnum;
import GYM.Backend.Exceptions.UsernameTakenException;
import GYM.Backend.Repositories.MembershipRepository;
import GYM.Backend.Repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final MembershipRepository membershipRepository;
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, MembershipRepository membershipRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.membershipRepository = membershipRepository;
    }

    public User sign_up(String name,String surname, int age, String username,String password){
        /**
         * encrypting password before saving
         */
        if (userRepository.findByUsername(username).isPresent()){
            throw new UsernameTakenException("Username already exists");
        }
        User user = new User(name, surname, age, username, passwordEncoder.encode(password));
        User savedUser = userRepository.save(user);
        Membership membership = new Membership();
        membership.setUser(user);
        membership.setMembershipType(MembershipTypeEnum.none);
        membershipRepository.save(membership);
        return savedUser;


    }
    @Transactional
    public User findUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @Transactional(readOnly = true)
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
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
