package com.lostandfound.config;

import com.lostandfound.entity.User;
import com.lostandfound.enums.UserRole;
import com.lostandfound.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Seeds the database with a default ADMIN account on first run.
 * Credentials: admin@institute.edu / admin123
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@institute.edu")) {
            User admin = User.builder()
                    .fullName("System Admin")
                    .email("admin@institute.edu")
                    .password(passwordEncoder.encode("admin123"))
                    .role(UserRole.ADMIN)
                    .build();
            userRepository.save(admin);
            log.info("Default ADMIN account created: admin@institute.edu / admin123");
        }

        if (!userRepository.existsByEmail("staff@institute.edu")) {
            User staff = User.builder()
                    .fullName("Staff Member")
                    .email("staff@institute.edu")
                    .password(passwordEncoder.encode("staff123"))
                    .role(UserRole.STAFF)
                    .build();
            userRepository.save(staff);
            log.info("Default STAFF account created: staff@institute.edu / staff123");
        }
    }
}
