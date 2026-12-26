package com.lms.learner_management_system.service;

import com.lms.learner_management_system.dto.ResourceResponse;
import com.lms.learner_management_system.entity.DownloadEvent;
import com.lms.learner_management_system.entity.LearningResource;
import com.lms.learner_management_system.entity.ResourceScope;
import com.lms.learner_management_system.entity.School;
import com.lms.learner_management_system.entity.User;
import com.lms.learner_management_system.exception.ResourceNotFoundException;
import com.lms.learner_management_system.repository.DownloadEventRepository;
import com.lms.learner_management_system.repository.LearningResourceRepository;
import com.lms.learner_management_system.repository.SchoolRepository;
import com.lms.learner_management_system.repository.UserRepository;
import com.lms.learner_management_system.security.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ResourceService {

    private final LearningResourceRepository learningResourceRepository;
    private final DownloadEventRepository downloadEventRepository;
    private final SchoolRepository schoolRepository;
    private final UserRepository userRepository;

    @Value("${app.storage.upload-dir:uploads/resources}")
    private String uploadDir;

    @Transactional
    public ResourceResponse upload(
            String title,
            String description,
            Integer grade,
            String subject,
            Integer year,
            ResourceScope scope,
            Long schoolId,
            String uploadedByUsername,
            MultipartFile file
    ) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is required");
        }

        String contentType = file.getContentType();
        if (contentType == null || !contentType.equals("application/pdf")) {
            throw new IllegalArgumentException("Only PDF files are allowed for now");
        }

        School school = null;
        if (schoolId != null) {
            school = schoolRepository.findById(schoolId)
                    .orElseThrow(() -> new ResourceNotFoundException("School not found: " + schoolId));
        }

        User uploader = userRepository.findByUsername(uploadedByUsername)
                .orElseThrow(() -> new ResourceNotFoundException("Uploader not found: " + uploadedByUsername));

        String safeName = UUID.randomUUID() + ".pdf";
        Path dir = Paths.get(uploadDir);
        Path target = dir.resolve(safeName);

        try {
            Files.createDirectories(dir);
            Files.copy(file.getInputStream(), target);
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file", e);
        }

        LearningResource resource = LearningResource.builder()
                .title(title)
                .description(description)
                .grade(grade)
                .subject(subject)
                .year(year)
                .scope(scope)
                .school(school)
                .fileReference(safeName)
                .fileType(contentType)
                .fileSize(file.getSize())
                .uploadedBy(uploader)
                .build();

        return toResponse(learningResourceRepository.save(resource));
    }

    public List<ResourceResponse> search(Integer grade, String subject, Integer year) {
        return learningResourceRepository.search(grade, subject, year)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ResourceResponse findById(Long id) {
        LearningResource resource = learningResourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found: " + id));
        return toResponse(resource);
    }

    @Transactional
    public FileSystemResource loadFileForDownload(Long id, Role role) {
        LearningResource resource = learningResourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found: " + id));

        DownloadEvent event = DownloadEvent.builder()
                .resource(resource)
                .school(resource.getSchool())
                .userRole(role)
                .build();
        downloadEventRepository.save(event);

        Path filePath = Paths.get(uploadDir).resolve(resource.getFileReference());
        if (!Files.exists(filePath)) {
            throw new ResourceNotFoundException("Stored file not found");
        }

        return new FileSystemResource(filePath);
    }

    private ResourceResponse toResponse(LearningResource r) {
        return ResourceResponse.builder()
                .id(r.getId())
                .title(r.getTitle())
                .description(r.getDescription())
                .grade(r.getGrade())
                .subject(r.getSubject())
                .year(r.getYear())
                .scope(r.getScope())
                .schoolId(r.getSchool() != null ? r.getSchool().getId() : null)
                .fileReference(r.getFileReference())
                .fileType(r.getFileType())
                .fileSize(r.getFileSize())
                .uploadedBy(r.getUploadedBy() != null ? r.getUploadedBy().getUsername() : null)
                .uploadedAt(r.getUploadedAt())
                .build();
    }
}