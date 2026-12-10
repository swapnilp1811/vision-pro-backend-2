// service/VisitService.java
package com.javasoft.service;

import com.javasoft.dto.VisitDto;
import com.javasoft.entity.VisitEntity;
import com.javasoft.repository.PatientRepository;
import com.javasoft.repository.VisitRepository;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class VisitService {

    private final VisitRepository visitRepository;
    private final PatientRepository patientRepository;
    private final ObjectMapper objectMapper;
    private final AuditLogService auditLogService;
    private final SyncVersionService syncVersionService;

    @Transactional
    public String saveVisit(VisitDto dto, String actorEmail) {
        String id = (dto.getId() != null && !dto.getId().isBlank())
                ? dto.getId().trim()
                : "VIS-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        String followUp = (dto.getFollowUpDate() != null && !dto.getFollowUpDate().isBlank())
                ? dto.getFollowUpDate().trim()
                : null;

        VisitEntity entity = VisitEntity.builder()
                .id(id)
                .patientId(dto.getPatientId())
                .date(dto.getDate())
                .chiefComplaint(dto.getChiefComplaint() != null ? dto.getChiefComplaint() : "")
                .visualAcuity(dto.getVisualAcuity())
                .iop(dto.getIop())
                .refraction(dto.getRefraction())
                .slitLampExam(dto.getSlitLampExam())
                .fundusExam(dto.getFundusExam())
                .assessment(dto.getAssessment() != null ? dto.getAssessment() : List.of())
                .plan(dto.getPlan() != null ? dto.getPlan() : "")
                .medications(dto.getMedications() != null ? dto.getMedications() : List.of())
                .followUpDate(followUp)
                .isDemo(Boolean.TRUE.equals(dto.getIsDemo()))
                .build();

        VisitEntity saved = visitRepository.save(entity);

        patientRepository.findById(saved.getPatientId()).ifPresent(p -> {
            p.setLastVisit(saved.getDate());
            patientRepository.save(p);
        });

        auditLogService.log(actorEmail, "visit", saved.getId(), "CREATE",
                "Saved clinical visit for patient " + saved.getPatientId());
        syncVersionService.bumpVersion();
        return saved.getId();
    }

    @Transactional
    public void deleteVisit(String visitId, String actorEmail) {
        visitRepository.deleteById(visitId);
        auditLogService.log(actorEmail, "visit", visitId, "DELETE", "Deleted visit " + visitId);
        syncVersionService.bumpVersion();
    }
}