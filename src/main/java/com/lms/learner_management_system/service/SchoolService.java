package com.lms.learner_management_system.service;

import com.lms.learner_management_system.dto.SchoolRequest;
import com.lms.learner_management_system.dto.SchoolResponse;
import com.lms.learner_management_system.entity.School;
import com.lms.learner_management_system.exception.ResourceNotFoundException;
import com.lms.learner_management_system.repository.SchoolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SchoolService {

    private final SchoolRepository schoolRepository;

    @Transactional
    public SchoolResponse create(SchoolRequest request) {
        if (schoolRepository.findByCode(request.getCode()).isPresent()) {
            throw new IllegalArgumentException("School code already exists: " + request.getCode());
        }

        School school = School.builder()
                .name(request.getName())
                .code(request.getCode())
                .circuit(request.getCircuit())
                .contactInfo(request.getContactInfo())
                .motto(request.getMotto())
                .address(request.getAddress())
                .logoUrl(request.getLogoUrl())
                .termDates(request.getTermDates())
                .active(true)
                .build();

        return toResponse(schoolRepository.save(school));
    }

    public List<SchoolResponse> findAll() {
        return schoolRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public SchoolResponse findById(Long id) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("School not found: " + id));
        return toResponse(school);
    }

    @Transactional
    public SchoolResponse update(Long id, SchoolRequest request) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("School not found: " + id));

        school.setName(request.getName());
        school.setCode(request.getCode());
        school.setCircuit(request.getCircuit());
        school.setContactInfo(request.getContactInfo());
        school.setMotto(request.getMotto());
        school.setAddress(request.getAddress());
        school.setLogoUrl(request.getLogoUrl());
        school.setTermDates(request.getTermDates());

        return toResponse(schoolRepository.save(school));
    }

    @Transactional
    public SchoolResponse deactivate(Long id) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("School not found: " + id));
        school.setActive(false);
        return toResponse(schoolRepository.save(school));
    }

    private SchoolResponse toResponse(School school) {
        return SchoolResponse.builder()
                .id(school.getId())
                .name(school.getName())
                .code(school.getCode())
                .circuit(school.getCircuit())
                .contactInfo(school.getContactInfo())
                .motto(school.getMotto())
                .address(school.getAddress())
                .logoUrl(school.getLogoUrl())
                .termDates(school.getTermDates())
                .active(school.getActive())
                .createdAt(school.getCreatedAt())
                .build();
    }
}