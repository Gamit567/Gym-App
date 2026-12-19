package GYM.Backend.Controller;

import GYM.Backend.Controller.MembershipController;
import GYM.Backend.Entites.Membership;
import GYM.Backend.Entites.User;
import GYM.Backend.Enum.MembershipTypeEnum;
import GYM.Backend.Service.MembershipService;
import GYM.Backend.Service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.test.web.servlet.MvcResult;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@WithMockUser
public class UserControllerTest {
    @MockitoBean
    private AuthenticationManager authenticationManager;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private UserService userService;

    private User user;
    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();



    @BeforeEach
    public void setUp() {
         user = new User("user","surname", 20, "user1", passwordEncoder.encode("password1"));
    }

    @Test
    public void createUserTest() throws Exception {
        User created = new User("random1", "randomsurname", 20, "randomuser", "hashed");
        when(userService.sign_up("random1", "randomsurname", 20, "randomuser", "password1"))
                .thenReturn(created);
        // pass in the params that the controller will reaad
        Map<String, String> params = new HashMap<>();
        params.put("name", "random1");
        params.put("surname", "randomsurname");
        params.put("age", "20");
        params.put("username", "randomuser");
        params.put("password", "password1");
        // send it to the correct path
        mockMvc.perform(
                        post("/user/createuser")
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(params))
                                .accept(MediaType.APPLICATION_JSON))
                // check the response is as intended
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("random1"))
                .andExpect(jsonPath("$.username").value("randomuser"));
    }

    @Test
    public void login() throws Exception{
        when(authenticationManager.authenticate(any()))
                .thenReturn(new UsernamePasswordAuthenticationToken("user1", null, List.of()));
        when(userService.findByUsername("user1")).thenReturn(user);
        Map<String, String> params = new HashMap<>();
        params.put("username","user1");
        params.put("password","password1");
        MvcResult action = mockMvc.perform(
                        post("/user/login")
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(params))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
        User result = objectMapper.readValue(action.getResponse().getContentAsString(), User.class);
        assertEquals(user.getUsername(), result.getUsername());
        assertEquals(user.getName(), result.getName());
    }

    @Test
    public void setName() throws Exception{
        User changed = new User("changedvalue", "surname", 20, "user1", "hashed");
        when(userService.changeName("changedvalue", 1L)).thenReturn(changed);
        // similar to createcustomer using params that the controller reads and compares its result.
        Map<String, String> params = new HashMap<>();
        params.put("id", "1");
        params.put("name","changedvalue");
        mockMvc.perform(
                        post("/user/changename")
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(params))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("changedvalue"));
    }
    @Test
    public void setSurname() throws Exception{
        User changed = new User("user", "changedvalue", 20, "user1", "hashed");
        when(userService.changeSurname("changedvalue", 1L)).thenReturn(changed);
        // similar to createcustomer using params that the controller reads and compares its result.
        Map<String, String> params = new HashMap<>();
        params.put("id", "1");
        params.put("surname","changedvalue");
        mockMvc.perform(
                        post("/user/changesurname")
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(params))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.surname").value("changedvalue"));
    }
    @Test
    public void setAge() throws Exception{
        User changed = new User("user", "surname", 19, "user1", "hashed");
        when(userService.changeAge(19, 1L)).thenReturn(changed);
        // similar to createcustomer using params that the controller reads and compares its result.
        Map<String, String> params = new HashMap<>();
        params.put("id", "1");
        params.put("age",String.valueOf(19));
        mockMvc.perform(
                        post("/user/changeage")
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(params))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.age").value("19"));
    }




    @Test
    public void setUsername() throws Exception{
        User changed = new User("user", "surname", 20, "changedvalue", "hashed");
        when(userService.changeUsername("changedvalue", 1L)).thenReturn(changed);
        // similar to createcustomer using params that the controller reads and compares its result.
        Map<String, String> params = new HashMap<>();
        params.put("id", "1");
        params.put("username","changedvalue");
        mockMvc.perform(
                        post("/user/changeusername")
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(params))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("changedvalue"));
    }


    @Test
    public void setPassword() throws Exception {
        User changed = new User("user", "surname", 20, "user1", "hashed");
        when(userService.changePassword("changedvalue", 1L)).thenReturn(changed);

        Map<String, String> params = new HashMap<>();
        params.put("id", "1");
        params.put("password", "changedvalue");

        mockMvc.perform(
                        post("/user/changepassword")
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(params))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("user1"))
                .andExpect(jsonPath("$.password").doesNotExist());

        verify(userService).changePassword("changedvalue", 1L);
    }

}