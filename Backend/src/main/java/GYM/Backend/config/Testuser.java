package GYM.Backend.config;

import GYM.Backend.Entites.Membership;
import GYM.Backend.Entites.User;
import GYM.Backend.Enum.MembershipTypeEnum;
import GYM.Backend.Repositories.MembershipRepository;
import GYM.Backend.Repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Profile("!test")
public class Testuser {

    @Bean
    CommandLineRunner seedUsers(UserRepository userRepository,
                                MembershipRepository membershipRepository,
                                PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("testuser").isEmpty()) {
                User user = userRepository.save(new User(
                        "Test", "User", 25, "testuser",
                        passwordEncoder.encode("password1234")));

                Membership membership = new Membership();
                membership.setUser(user);
                membership.setMembershipType(MembershipTypeEnum.none);
                membershipRepository.save(membership);
            }
        };
    }
}