package GYM.Backend.config;

import GYM.Backend.Entites.User;

public class UserResponse {
    public Long id;
    public String name;
    public int age;
    public String username;


    public UserResponse(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.age = user.getAge();
        this.username = user.getUsername();
    }
}
