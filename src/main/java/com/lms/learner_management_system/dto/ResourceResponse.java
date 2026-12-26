package com.lms.learner_management_system.dto;

import com.lms.learner_management_system.entity.ResourceScope;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ResourceResponse {
    private Long id;
    private String title;
    private String description;
    private Integer grade;
    private String subject;
    private Integer year;
    private ResourceScope scope;
    private Long schoolId;
    private String fileReference;
    private String fileType;
    private Long fileSize;
    private String uploadedBy;
    private LocalDateTime uploadedAt;
}