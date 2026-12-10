package com.javasoft.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class PrescriptionDto {
    private String id;
    @NotBlank
    private String patientId;
    @NotBlank
    private String date;
    private Map<String, Object> vision;
    private List<Map<String, Object>> medications;
    private String notes;
    private String followUpDate;
    private Boolean isDemo;
}