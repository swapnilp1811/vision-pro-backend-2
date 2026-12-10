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
public class ClinicSnapshotDto {
    private long version;
    private Map<String, Object> config;
    private List<PatientSnapshotDto> patients;
    private List<AppointmentDto> appointments;
    private List<InvoiceDto> invoices;
    private List<MedicineDto> medicines;
    private List<Map<String, Object>> unassignedImages;
    private List<Map<String, Object>> auditLogs;
}