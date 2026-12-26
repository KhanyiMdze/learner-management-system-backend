package com.lms.learner_management_system.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class AnnouncementResponse {
    private Long id;
    private String title;
    private String content;
    private LocalDate publishDate;
    private LocalDate expiryDate;
    private Long schoolId;
    private String createdBy;
    private LocalDateTime createdAt;
}