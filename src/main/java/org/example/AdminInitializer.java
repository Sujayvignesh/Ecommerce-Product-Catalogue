
package org.example;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    CommandLineRunner createAdmin(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.username:}") String username,
            @Value("${app.admin.password:}") String password) {

        return args -> {

            if (username.isBlank() || password.isBlank()) {
                return;
            }

            if (!userRepository.existsByUsername(username)) {
                AppUser admin = new AppUser(
                        username,
                        passwordEncoder.encode(password),
                        "ADMIN"
                );

                userRepository.save(admin);
            }
        };
    }
}
