package com.lms.learner_management_system.controller;

import com.lms.learner_management_system.dto.ResourceResponse;
import com.lms.learner_management_system.entity.ResourceScope;
import com.lms.learner_management_system.security.Role;
import com.lms.learner_management_system.service.ResourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
@RequiredArgsConstructor
public class ResourceController {

    private final ResourceService resourceService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResourceResponse> upload(
            @RequestParam String title,
            @RequestParam(required = false) String description,
            @RequestParam Integer grade,
            @RequestParam String subject,
            @RequestParam Integer year,
            @RequestParam ResourceScope scope,
            @RequestParam(required = false) Long schoolId,
            @RequestPart("file") MultipartFile file,
            Authentication authentication
    ) {
        ResourceResponse response = resourceService.upload(
                title,
                description,
                grade,
                subject,
                year,
                scope,
                schoolId,
                authentication.getName(),
                file
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<ResourceResponse> search(
            @RequestParam(required = false) Integer grade,
            @RequestParam(required = false) String subject,
            @RequestParam(required = false) Integer year
    ) {
        return resourceService.search(grade, subject, year);
    }

    @GetMapping("/{id}")
    public ResourceResponse findById(@PathVariable Long id) {
        return resourceService.findById(id);
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<FileSystemResource> download(
            @PathVariable Long id,
            Authentication authentication
    ) {
        Role role = authentication.getAuthorities().stream()
                .findFirst()
                .map(a -> Role.valueOf(a.getAuthority().replace("ROLE_", "")))
                .orElse(Role.PUBLIC);

        FileSystemResource file = resourceService.loadFileForDownload(id, role);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getFilename() + "\"")
                .body(file);
    }
}