package GYM.Backend.Controller;


import GYM.Backend.Entites.Membership;
import GYM.Backend.Entites.User;
import GYM.Backend.Service.UserService;
import GYM.Backend.config.UserResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("user")
public class UserController {
    public UserService userService;
    private final AuthenticationManager authenticationManager;
    public UserController(UserService userService, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/createuser")
    public ResponseEntity<UserResponse> createUser(@RequestBody Map<String, String> params){
        String name = String.valueOf(params.get("name"));
        int age = Integer.valueOf(params.get("age"));
        String surname = String.valueOf(params.get("surname"));
        String username = String.valueOf(params.get("username"));
        String password = String.valueOf(params.get("password"));
        User user = userService.sign_up(name, surname, age, username, password);
        return ResponseEntity.ok( new UserResponse(user));
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@RequestBody Map<String, String> params, HttpServletRequest request) {

        String username = String.valueOf(params.get("username"));
        String password = String.valueOf(params.get("password"));

        UsernamePasswordAuthenticationToken authRequest =
                new UsernamePasswordAuthenticationToken(username, password);

        Authentication authResult = authenticationManager.authenticate(authRequest);

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authResult);
        SecurityContextHolder.setContext(context);

        HttpSession session = request.getSession(true);
        session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, context);
        User found = userService.findByUsername(authResult.getName());
        return ResponseEntity.ok(new UserResponse(found));
    }

    @PostMapping("/changename")
    public ResponseEntity<UserResponse> changeName(@RequestBody Map<String, String> params){
        String name = String.valueOf(params.get("name"));
        Long id = Long.valueOf(params.get("id"));
        User user  = userService.changeName(name, id);
        return ResponseEntity.ok(new UserResponse(user));

    }
    @PostMapping("/changesurname")
    public ResponseEntity<UserResponse> changeSurname(@RequestBody Map<String, String> params){
        String surname = String.valueOf(params.get("surname"));
        Long id = Long.valueOf(params.get("id"));
        User user  = userService.changeSurname(surname, id);
        return ResponseEntity.ok(new UserResponse(user));

    }

    @PostMapping("/changeage")
    public ResponseEntity<UserResponse> changeAge(@RequestBody Map<String, String> params){
        int age = Integer.parseInt(String.valueOf(params.get("age")));
        Long id = Long.valueOf(params.get("id"));
        User user  = userService.changeAge(age, id);
        return ResponseEntity.ok(new UserResponse(user));

    }


    @PostMapping("/changeusername")
    public ResponseEntity<UserResponse> changeUsername(@RequestBody Map<String, String> params){
        String username = String.valueOf(params.get("username"));
        Long id = Long.valueOf(params.get("id"));
        User user  = userService.changeUsername(username, id);
        return ResponseEntity.ok(new UserResponse(user));

    }

    @PostMapping("/changepassword")
    public ResponseEntity<UserResponse> changePassword(@RequestBody Map<String, String> params){
        String password = String.valueOf(params.get("password"));
        Long id = Long.valueOf(params.get("id"));
        User user  = userService.changePassword(password, id);
        return ResponseEntity.ok(new UserResponse(user));

    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(new UserResponse(userService.findUserById(id)));
    }

}
