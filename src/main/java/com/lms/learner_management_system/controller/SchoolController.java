package com.lms.learner_management_system.controller;

import com.lms.learner_management_system.dto.SchoolRequest;
import com.lms.learner_management_system.dto.SchoolResponse;
import com.lms.learner_management_system.service.SchoolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schools")
@RequiredArgsConstructor
public class SchoolController {

    private final SchoolService schoolService;

    @PostMapping
    public ResponseEntity<SchoolResponse> create(@Valid @RequestBody SchoolRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(schoolService.create(request));
    }

    @GetMapping
    public List<SchoolResponse> findAll() {
        return schoolService.findAll();
    }

    @GetMapping("/{id}")
    public SchoolResponse findById(@PathVariable Long id) {
        return schoolService.findById(id);
    }

    @PutMapping("/{id}")
    public SchoolResponse update(@PathVariable Long id, @Valid @RequestBody SchoolRequest request) {
        return schoolService.update(id, request);
    }

    @PatchMapping("/{id}/deactivate")
    public SchoolResponse deactivate(@PathVariable Long id) {
        return schoolService.deactivate(id);
    }
}