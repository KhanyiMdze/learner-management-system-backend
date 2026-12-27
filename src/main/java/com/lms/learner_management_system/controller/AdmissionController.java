package com.lms.learner_management_system.controller;

import com.lms.learner_management_system.dto.AdmissionEnquiryRequest;
import com.lms.learner_management_system.service.AdmissionPdfService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admissions")
@RequiredArgsConstructor
public class AdmissionController {

    private final AdmissionPdfService admissionPdfService;

    @PostMapping("/enquiry/pdf")
    public ResponseEntity<byte[]> generateEnquiryPdf(@Valid @RequestBody AdmissionEnquiryRequest request) {
        byte[] pdf = admissionPdfService.generateEnquiryPdf(request);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"admission-enquiry.pdf\"")
                .body(pdf);
    }
}