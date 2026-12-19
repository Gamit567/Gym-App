package GYM.Backend.config;

import GYM.Backend.Entites.User;

public class UserResponse {
    public Long id;
    public String name;
    public String surname;
    public int age;
    public String username;


    public UserResponse(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.surname = user.getSurname();
        this.age = user.getAge();
        this.username = user.getUsername();
    }
}
