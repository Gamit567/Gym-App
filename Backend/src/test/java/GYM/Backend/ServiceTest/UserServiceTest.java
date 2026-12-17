package GYM.Backend.ServiceTest;

import GYM.Backend.Entites.User;
import GYM.Backend.Repositories.UserRepository;
import GYM.Backend.Service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock private UserRepository userRepository;
    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private UserService userService;
    private User user;



    @BeforeEach
    public void setup(){
        userService = new UserService(userRepository,passwordEncoder);
        user = new User();
        user.setName("love");
    }

    /**
     * checking the create account function with correct details
     *  compares to see if all fields where initated correctly
     */
    @Test
    public void createUser(){
        when(userRepository.findByUsername("jdoe")).thenReturn(Optional.empty());
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));
        User result = userService.sign_up("John", "Doe", 30, "jdoe", "plainPassword");
        // assert the returned user
        assertEquals("John", result.getName());
        assertEquals("Doe", result.getSurname());
        assertEquals(30, result.getAge());
        assertEquals("jdoe", result.getUsername());

    }

    /**
     * checking the create account where the username is already used
     * should return an error that the username was taken
     */
    @Test
    public void signUp_usernametaken() {
        when(userRepository.findByUsername("jdoe")).thenReturn(Optional.of(user));

        assertThrows(RuntimeException.class,
                () -> userService.sign_up("John", "Doe", 30, "jdoe", "pw"));

        verify(userRepository, never()).save(any(User.class));
    }

    /**
     * if checking the password attempt
     */
    @Test
    public void login_attempt() {
        User stored = new User("John", "Doe", 30, "jdoe", passwordEncoder.encode("plainPassword"));
        when(userRepository.findByUsername("jdoe")).thenReturn(Optional.of(stored));

        User result = userService.authenticate("jdoe", "plainPassword");

        assertSame(stored, result);
    }

    /**
     * checking for a fake username
     */
    @Test
    public void login_fakeusername() {
        when(userRepository.findByUsername("ghost")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> userService.authenticate("ghost", "pw"));
    }

    /**
     * checking for incrrect password
     */
    @Test
    public void authenticate_wrongPassword() {
        when(userRepository.findByUsername("jdoe")).thenReturn(Optional.of(user));

        assertThrows(RuntimeException.class, () -> userService.authenticate("jdoe", "wrong"));
    }

    /**
     * the change items tests
     */
    @Test
    public void setNameTest() {
        when(userRepository.findById(anyLong())).thenReturn(Optional.of(user));
        userService.changeName("jack", 1l);

        assertEquals("jack", user.getName());
    }

    @Test
    public void setSurnameTest() {
        when(userRepository.findById(anyLong())).thenReturn(Optional.of(user));
        userService.changeSurname("dane", 1l);

        assertEquals("dane", user.getSurname());
    }
    @Test
    public void setAgeTest() {
        when(userRepository.findById(anyLong())).thenReturn(Optional.of(user));
        userService.changeAge(44, 1l);

        assertEquals(44, user.getAge());
    }
    @Test
    public void setUsernameTest() {
        when(userRepository.findById(anyLong())).thenReturn(Optional.of(user));
        userService.changeUsername("changeuser", 1l);

        assertEquals("changeuser", user.getUsername());
    }
    @Test
    public void setPasswordTest() {
        when(userRepository.findById(anyLong())).thenReturn(Optional.of(user));
        userService.changePassword("changeuserpassword", 1l);

        assertTrue(passwordEncoder.matches("changeuserpassword", user.getPassword()));
    }
}
