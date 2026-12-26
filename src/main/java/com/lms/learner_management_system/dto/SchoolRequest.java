package com.lms.learner_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SchoolRequest {

    @NotBlank(message = "School name is required")
    @Size(max = 200)
    private String name;

    @NotBlank(message = "School code is required")
    @Size(max = 50)
    private String code;

    @Size(max = 150)
    private String circuit;

    @Size(max = 500)
    private String contactInfo;

    @Size(max = 200)
    private String motto;

    @Size(max = 300)
    private String address;

    @Size(max = 500)
    private String logoUrl;

    private String termDates;
}