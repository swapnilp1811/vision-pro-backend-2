package com.javasoft.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DiagnosticReportRequest {
    private String id;
    @NotBlank
    private String patientId;
    @NotBlank
    private String date;
    @NotBlank
    private String type;
    private String summary;
    private String imageUrl;
    private String sourceDevice;
    private Boolean isDemo;
}