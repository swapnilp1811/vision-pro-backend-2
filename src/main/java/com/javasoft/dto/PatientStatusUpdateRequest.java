package com.javasoft.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PatientStatusUpdateRequest {
    @NotBlank
    private String status;
}