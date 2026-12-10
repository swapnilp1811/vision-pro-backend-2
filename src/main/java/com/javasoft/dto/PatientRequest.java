package com.javasoft.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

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
