package com.lms.learner_management_system.dto;

import com.lms.learner_management_system.security.Role;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class UserResponse {
    private Long id;
    private String username;
    private Role role;
    private Long schoolId;
    private String studentNumber;
    private Boolean active;
    private LocalDateTime createdAt;
}