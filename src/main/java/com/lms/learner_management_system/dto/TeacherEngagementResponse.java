package com.lms.learner_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TeacherEngagementResponse {
    private Long schoolId;
    private String schoolName;
    private Long teacherDownloads;
}