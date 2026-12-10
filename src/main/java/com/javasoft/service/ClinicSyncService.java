package com.javasoft.service;

import com.javasoft.dto.*;
import com.javasoft.repository.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class ClinicSyncService {

    private final SyncVersionService syncVersionService;
    private final ConfigurationService configurationService;
    private final PatientRepository patientRepository;
    private final VisitRepository visitRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final DiagnosticReportRepository reportRepository;
    private final AppointmentRepository appointmentRepository;
    private final InvoiceRepository invoiceRepository;
    private final MedicineRepository medicineRepository;
    private final UnassignedImageRepository unassignedImageRepository;
    private final AuditLogRepository auditLogRepository;
    private final ObjectMapper objectMapper;

    public long getCurrentVersion() {
        return syncVersionService.getCurrentVersion();
    }

    @Transactional(readOnly = true)
    public ClinicSnapshotDto getFullSnapshot() {
        var visitsByPatient = visitRepository.findAll().stream()
                .map(v -> objectMapper.convertValue(v, VisitDto.class))
                .collect(Collectors.groupingBy(VisitDto::getPatientId));

        var rxByPatient = prescriptionRepository.findAll().stream()
                .map(p -> objectMapper.convertValue(p, PrescriptionDto.class))
                .collect(Collectors.groupingBy(PrescriptionDto::getPatientId));

        var reportsByPatient = reportRepository.findAll().stream()
                .map(r -> objectMapper.convertValue(r, DiagnosticReportRequest.class))
                .collect(Collectors.groupingBy(DiagnosticReportRequest::getPatientId));

        List<PatientSnapshotDto> patients = patientRepository.findAll().stream()
                .map(p -> PatientSnapshotDto.builder()
                        .id(p.getId())
                        .name(p.getName())
                        .age(p.getAge())
                        .gender(p.getGender())
                        .contact(p.getContact())
                        .lastVisit(p.getLastVisit())
                        .medicalHistory(p.getMedicalHistory())
                        .surgicalHistory(p.getSurgicalHistory())
                        .visits(visitsByPatient.getOrDefault(p.getId(), List.of()))
                        .prescriptions(rxByPatient.getOrDefault(p.getId(), List.of()))
                        .diagnosticReports(reportsByPatient.getOrDefault(p.getId(), List.of()))
                        .status(p.getStatus())
                        .isDemo(p.getIsDemo())
                        .build())
                .toList();

        return ClinicSnapshotDto.builder()
                .version(syncVersionService.getCurrentVersion())
                .config(configurationService.getConfigurationMap())
                .patients(patients)
                .appointments(appointmentRepository.findAll().stream()
                        .map(a -> objectMapper.convertValue(a, AppointmentDto.class)).toList())
                .invoices(invoiceRepository.findAll().stream()
                        .map(i -> objectMapper.convertValue(i, InvoiceDto.class)).toList())
                .medicines(medicineRepository.findAll().stream()
                        .map(m -> objectMapper.convertValue(m, MedicineDto.class)).toList())
                .unassignedImages(unassignedImageRepository.findAll().stream()
                        .map(u -> objectMapper.convertValue(u, new TypeReference<Map<String, Object>>() {})).toList())
                .auditLogs(auditLogRepository.findTop250ByOrderByIdDesc().stream()
                        .map(l -> objectMapper.convertValue(l, new TypeReference<Map<String, Object>>() {})).toList())
                .build();
    }
}