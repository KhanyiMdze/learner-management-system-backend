package com.lms.learner_management_system.controller;

import com.lms.learner_management_system.dto.DownloadsPerSchoolResponse;
import com.lms.learner_management_system.dto.PopularResourceResponse;
import com.lms.learner_management_system.dto.TeacherEngagementResponse;
import com.lms.learner_management_system.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/downloads-per-school")
    public List<DownloadsPerSchoolResponse> downloadsPerSchool() {
        return analyticsService.downloadsPerSchool();
    }

    @GetMapping("/popular-resources")
    public List<PopularResourceResponse> popularResources() {
        return analyticsService.popularResources();
    }

    @GetMapping("/teacher-engagement")
    public List<TeacherEngagementResponse> teacherEngagement() {
        return analyticsService.teacherEngagement();
    }

    @GetMapping("/export/csv")
    public ResponseEntity<byte[]> exportCsv() {
        String csv = analyticsService.exportCsv();
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("text/csv"))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"lms-analytics.csv\"")
                .body(csv.getBytes());
    }
}