package com.lms.learner_management_system.controller;

import com.lms.learner_management_system.dto.LoginRequest;
import com.lms.learner_management_system.dto.LoginResponse;
import com.lms.learner_management_system.security.JwtService;
import com.lms.learner_management_system.security.Role;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;

    // Temporary seeded admin login until User entity is built in Step 4
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        if (!ADMIN_USERNAME.equals(request.getUsername()) || !ADMIN_PASSWORD.equals(request.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        String token = jwtService.generateToken(ADMIN_USERNAME, Role.SUPER_ADMIN);
        return LoginResponse.builder()
                .token(token)
                .username(ADMIN_USERNAME)
                .role(Role.SUPER_ADMIN)
                .build();
    }
}