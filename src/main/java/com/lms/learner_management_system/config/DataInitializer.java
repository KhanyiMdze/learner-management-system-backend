package com.lms.learner_management_system.config;

import com.lms.learner_management_system.entity.User;
import com.lms.learner_management_system.repository.UserRepository;
import com.lms.learner_management_system.security.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = User.builder()
                    .username("admin")
                    .passwordHash(passwordEncoder.encode("admin123"))
                    .role(Role.SUPER_ADMIN)
                    .active(true)
                    .build();
            userRepository.save(admin);
        }
    }
}