
package com.guty.siemlite.security.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.guty.siemlite.security.model.Role;
import com.guty.siemlite.security.model.User;
import com.guty.siemlite.security.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Value("${DEMO_ADMIN_PASSWORD:}")
    private String adminPassword;

    @Value("${DEMO_ANALYST_PASSWORD:}")
    private String analystPassword;

    @Value("${DEMO_VIEWER_PASSWORD:}")
    private String viewerPassword;

    @Bean
    public CommandLineRunner seedDefaultUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            createUserIfMissing(userRepository, passwordEncoder,
                    "admin", adminPassword, Role.ADMIN);

            createUserIfMissing(userRepository, passwordEncoder,
                    "analyst", analystPassword, Role.ANALYST);

            createUserIfMissing(userRepository, passwordEncoder,
                    "viewer", viewerPassword, Role.VIEWER);
        };
    }

    private void createUserIfMissing(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            String username,
            String rawPassword,
            Role role
    ) {
        if (rawPassword == null || rawPassword.isBlank()) {
            return;
        }

        if (!userRepository.existsByUsername(username)) {
            User user = new User(
                    username,
                    passwordEncoder.encode(rawPassword),
                    role
            );
            userRepository.save(user);
        }
    }
}
