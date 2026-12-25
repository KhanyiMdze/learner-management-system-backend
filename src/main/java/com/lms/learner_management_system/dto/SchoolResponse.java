package com.lms.learner_management_system.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class SchoolResponse {
    private Long id;
    private String name;
    private String code;
    private String circuit;
    private String contactInfo;
    private Boolean active;
    private LocalDateTime createdAt;
}