package com.lms.learner_management_system.service;

import com.lms.learner_management_system.dto.AnnouncementRequest;
import com.lms.learner_management_system.dto.AnnouncementResponse;
import com.lms.learner_management_system.entity.Announcement;
import com.lms.learner_management_system.entity.School;
import com.lms.learner_management_system.entity.User;
import com.lms.learner_management_system.exception.ResourceNotFoundException;
import com.lms.learner_management_system.repository.AnnouncementRepository;
import com.lms.learner_management_system.repository.SchoolRepository;
import com.lms.learner_management_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnnouncementService {

    private final AnnouncementRepository announcementRepository;
    private final SchoolRepository schoolRepository;
    private final UserRepository userRepository;

    @Transactional
    public AnnouncementResponse create(AnnouncementRequest request, String createdByUsername) {
        School school = schoolRepository.findById(request.getSchoolId())
                .orElseThrow(() -> new ResourceNotFoundException("School not found: " + request.getSchoolId()));

        User creator = userRepository.findByUsername(createdByUsername)
                .orElse(null);

        Announcement announcement = Announcement.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .publishDate(request.getPublishDate() != null ? request.getPublishDate() : LocalDate.now())
                .expiryDate(request.getExpiryDate())
                .school(school)
                .createdBy(creator)
                .build();

        return toResponse(announcementRepository.save(announcement));
    }

    public List<AnnouncementResponse> findBySchool(Long schoolId, boolean activeOnly) {
        List<Announcement> list = activeOnly
                ? announcementRepository.findActiveBySchoolId(schoolId, LocalDate.now())
                : announcementRepository.findBySchoolIdOrderByPublishDateDesc(schoolId);

        return list.stream().map(this::toResponse).toList();
    }

    @Transactional
    public void delete(Long id) {
        if (!announcementRepository.existsById(id)) {
            throw new ResourceNotFoundException("Announcement not found: " + id);
        }
        announcementRepository.deleteById(id);
    }

    private AnnouncementResponse toResponse(Announcement a) {
        return AnnouncementResponse.builder()
                .id(a.getId())
                .title(a.getTitle())
                .content(a.getContent())
                .publishDate(a.getPublishDate())
                .expiryDate(a.getExpiryDate())
                .schoolId(a.getSchool().getId())
                .createdBy(a.getCreatedBy() != null ? a.getCreatedBy().getUsername() : null)
                .createdAt(a.getCreatedAt())
                .build();
    }
}