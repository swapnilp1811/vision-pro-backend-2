package com.javasoft.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AppointmentDto {
    private String id;
    @NotBlank
    private String patientId;
    @NotBlank
    private String patientName;
    @NotBlank
    private String date;
    @NotBlank
    private String time;
    @NotNull
    private Integer duration;
    @NotBlank private String type;
    @NotBlank private String status;
    private String notes;
    private Boolean isDemo;
}