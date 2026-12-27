package com.lms.learner_management_system.config;

import com.lms.learner_management_system.entity.School;
import com.lms.learner_management_system.entity.User;
import com.lms.learner_management_system.repository.SchoolRepository;
import com.lms.learner_management_system.repository.UserRepository;
import com.lms.learner_management_system.security.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final SchoolRepository schoolRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedAdmin();
        seedSchools();
    }

    private void seedAdmin() {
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

    private void seedSchools() {
        if (schoolRepository.count() == 0) {
            List<School> mockSchools = List.of(
                    School.builder().name("Ntabankulu Secondary School").code("NTB001").circuit("Amajuba Circuit").active(true).build(),
                    School.builder().name("Sisonke High School").code("SSK002").circuit("Amajuba Circuit").active(true).build(),
                    School.builder().name("Ethembeni Secondary School").code("ETM003").circuit("Amajuba Circuit").active(true).build(),
                    School.builder().name("Zwelitsha High School").code("ZWL004").circuit("Amajuba Circuit").active(true).build(),
                    School.builder().name("Mthatha Secondary School").code("MTH005").circuit("Amajuba Circuit").active(true).build(),
                    School.builder().name("Cofimvaba Secondary School").code("CFV006").circuit("Amajuba Circuit").active(true).build(),
                    School.builder().name("Ngcobo High School").code("NGC007").circuit("Amajuba Circuit").active(true).build(),
                    School.builder().name("Queenstown Secondary").code("QTN008").circuit("Amajuba Circuit").active(true).build(),
                    School.builder().name("Butterworth High School").code("BTW009").circuit("Amajuba Circuit").active(true).build(),
                    School.builder().name("Idutywa Secondary School").code("IDT010").circuit("Amajuba Circuit").active(true).build()
            );
            schoolRepository.saveAll(mockSchools);
        }
    }
}