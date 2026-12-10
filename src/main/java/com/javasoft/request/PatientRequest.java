package com.javasoft.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class PatientRequest {
    private String id;
    @NotBlank
    private String name;
    @NotNull
    @Min(0) private Integer age;
    @NotBlank private String gender;
    @NotBlank private String contact;
    private List<String> medicalHistory;
    private String status;
    private Boolean isDemo;
}