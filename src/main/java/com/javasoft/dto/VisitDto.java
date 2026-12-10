package com.javasoft.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class VisitDto {
    private String id;
    @NotBlank private String patientId;
    @NotBlank
    private String date;
    @NotBlank
    private String chiefComplaint;
    private Map<String, Object> visualAcuity;
    private Map<String, Object> iop;
    private Map<String, Object> refraction;
    private Map<String, Object> slitLampExam;
    private Map<String, Object> fundusExam;
    private List<String> assessment;
    private String plan;
    private List<Map<String, Object>> medications;
    private String followUpDate;
    private Boolean isDemo;
}