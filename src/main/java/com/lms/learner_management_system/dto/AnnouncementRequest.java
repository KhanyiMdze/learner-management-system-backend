package com.lms.learner_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AnnouncementRequest {

    @NotBlank
    @Size(max = 250)
    private String title;

    @NotBlank
    private String content;

    private LocalDate publishDate;

    private LocalDate expiryDate;

    @NotNull
    private Long schoolId;
}