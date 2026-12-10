// service/PatientService.java
package com.javasoft.service;

import com.javasoft.dto.PatientRequest;
import com.javasoft.entity.PatientEntity;
import com.javasoft.repository.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final VisitRepository visitRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final DiagnosticReportRepository reportRepository;
    private final AppointmentRepository appointmentRepository;
    private final InvoiceRepository invoiceRepository;
    private final AuditLogService auditLogService;
    private final SyncVersionService syncVersionService;

    @Transactional
    public String createPatient(PatientRequest req, String actorEmail) {
        String id = (req.getId() != null && !req.getId().isBlank())
                ? req.getId()
                : "PAT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        PatientEntity entity = PatientEntity.builder()
                .id(id)
                .name(req.getName().trim())
                .age(req.getAge())
                .gender(req.getGender())
                .contact(req.getContact().trim())
                .lastVisit(LocalDate.now().toString())
                .status(req.getStatus() != null ? req.getStatus() : "Waiting")
                .medicalHistory(req.getMedicalHistory() != null ? req.getMedicalHistory() : List.of())
                .isDemo(Boolean.TRUE.equals(req.getIsDemo()))
                .build();

        patientRepository.save(entity);
        auditLogService.log(actorEmail, "patient", id, "CREATE", "Registered patient " + entity.getName());
        syncVersionService.bumpVersion();
        return id;
    }

    @Transactional
    public void updatePatient(String patientId, PatientRequest req, String actorEmail) {
        PatientEntity entity = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found."));
        entity.setName(req.getName().trim());
        entity.setAge(req.getAge());
        entity.setGender(req.getGender());
        entity.setContact(req.getContact().trim());
        if (req.getMedicalHistory() != null) entity.setMedicalHistory(req.getMedicalHistory());
        if (req.getStatus() != null) entity.setStatus(req.getStatus());

        patientRepository.save(entity);
        auditLogService.log(actorEmail, "patient", patientId, "UPDATE", "Updated patient " + entity.getName());
        syncVersionService.bumpVersion();
    }

    @Transactional
    public void updateQueueStatus(String patientId, String status, String actorEmail) {
        PatientEntity entity = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found."));
        entity.setStatus(status);
        entity.setLastVisit(LocalDate.now().toString());
        patientRepository.save(entity);
        auditLogService.log(actorEmail, "patient", patientId, "STATUS_CHANGE",
                entity.getName() + " moved to " + status);
        syncVersionService.bumpVersion();
    }

    @Transactional
    public void deletePatientCascade(String patientId, String actorEmail) {
        visitRepository.deleteByPatientId(patientId);
        prescriptionRepository.deleteByPatientId(patientId);
        reportRepository.deleteByPatientId(patientId);
        appointmentRepository.deleteByPatientId(patientId);
        invoiceRepository.deleteByPatientId(patientId);
        patientRepository.deleteById(patientId);
        auditLogService.log(actorEmail, "patient", patientId, "DELETE", "Deleted patient record " + patientId);
        syncVersionService.bumpVersion();
    }
}