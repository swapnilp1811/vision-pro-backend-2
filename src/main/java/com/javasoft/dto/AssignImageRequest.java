package com.javasoft.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AssignImageRequest {
    @NotBlank
    private String patientId;
    private String summary;
}