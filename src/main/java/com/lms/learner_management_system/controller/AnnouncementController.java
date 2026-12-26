package com.lms.learner_management_system.controller;

import com.lms.learner_management_system.dto.AnnouncementRequest;
import com.lms.learner_management_system.dto.AnnouncementResponse;
import com.lms.learner_management_system.service.AnnouncementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schools/{schoolId}/announcements")
@RequiredArgsConstructor
public class AnnouncementController {

    private final AnnouncementService announcementService;

    @PostMapping
    public ResponseEntity<AnnouncementResponse> create(
            @PathVariable Long schoolId,
            @Valid @RequestBody AnnouncementRequest request,
            Authentication authentication
    ) {
        request.setSchoolId(schoolId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(announcementService.create(request, authentication.getName()));
    }

    @GetMapping
    public List<AnnouncementResponse> list(
            @PathVariable Long schoolId,
            @RequestParam(defaultValue = "true") boolean activeOnly
    ) {
        return announcementService.findBySchool(schoolId, activeOnly);
    }

    @DeleteMapping("/{announcementId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long schoolId,
            @PathVariable Long announcementId
    ) {
        announcementService.delete(announcementId);
        return ResponseEntity.noContent().build();
    }
}