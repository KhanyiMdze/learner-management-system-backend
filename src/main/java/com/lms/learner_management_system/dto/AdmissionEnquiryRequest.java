package com.lms.learner_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AdmissionEnquiryRequest {

    @NotNull(message = "School ID is required")
    private Long schoolId;

    @NotBlank(message = "Learner full name is required")
    @Size(max = 200)
    private String learnerFullName;

    @NotBlank(message = "Parent/guardian name is required")
    @Size(max = 200)
    private String guardianName;

    @NotBlank(message = "Contact number is required")
    @Size(max = 50)
    private String contactNumber;

    @Size(max = 200)
    private String email;

    @NotBlank(message = "Grade applying for is required")
    @Size(max = 50)
    private String gradeApplyingFor;

    @Size(max = 200)
    private String previousSchool;

    @Size(max = 500)
    private String notes;
}