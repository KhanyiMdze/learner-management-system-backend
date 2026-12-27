package com.lms.learner_management_system.controller;

import com.lms.learner_management_system.dto.LoginRequest;
import com.lms.learner_management_system.dto.LoginResponse;
import com.lms.learner_management_system.dto.RegisterLearnerRequest;
import com.lms.learner_management_system.entity.School;
import com.lms.learner_management_system.entity.User;
import com.lms.learner_management_system.repository.SchoolRepository;
import com.lms.learner_management_system.repository.UserRepository;
import com.lms.learner_management_system.security.JwtService;
import com.lms.learner_management_system.security.Role;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final SchoolRepository schoolRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Account is deactivated");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        String token = jwtService.generateToken(user.getUsername(), user.getRole());
        return LoginResponse.builder()
                .token(token)
                .username(user.getUsername())
                .role(user.getRole())
                .build();
    }

    @PostMapping("/register")
    public LoginResponse registerLearner(@Valid @RequestBody RegisterLearnerRequest request) {
        School school = schoolRepository.findAll()
                .stream()
                .filter(s -> s.getName().equalsIgnoreCase(request.getSchoolName()))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "School not found"));

        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already taken");
        }

        User learner = User.builder()
                .username(request.getUsername())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .role(Role.LEARNER)
                .school(school)
                .active(true)
                .build();

        userRepository.save(learner);

        String token = jwtService.generateToken(learner.getUsername(), learner.getRole());
        return LoginResponse.builder()
                .token(token)
                .username(learner.getUsername())
                .role(learner.getRole())
                .build();
    }
}