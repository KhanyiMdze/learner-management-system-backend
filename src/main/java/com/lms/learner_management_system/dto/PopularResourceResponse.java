package com.lms.learner_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PopularResourceResponse {
    private Long resourceId;
    private String title;
    private String subject;
    private Long downloads;
}