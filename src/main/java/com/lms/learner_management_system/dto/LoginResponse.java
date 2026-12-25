package com.lms.learner_management_system.dto;

import com.lms.learner_management_system.security.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {
    private String token;
    private String username;
    private Role role;
}