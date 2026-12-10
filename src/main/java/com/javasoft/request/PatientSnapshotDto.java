package com.javasoft.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PatientSnapshotDto {
    private String id;
    private String name;
    private Integer age;
    private String gender;
    private String contact;
    private String lastVisit;
    private List<String> medicalHistory;
    private List<Map<String, Object>> surgicalHistory;
    private List<DiagnosticReportRequest> diagnosticReports;
    private List<VisitDto> visits;
    private List<PrescriptionDto> prescriptions;
    private String status;
    private Boolean isDemo;
}