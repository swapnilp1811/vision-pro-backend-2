package com.javasoft.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PatientStatusUpdateRequest {
    @NotBlank
    private String status;
}