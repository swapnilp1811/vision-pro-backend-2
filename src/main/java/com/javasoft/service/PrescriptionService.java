// service/PrescriptionService.java
package com.javasoft.service;

import com.javasoft.dto.PrescriptionDto;
import com.javasoft.entity.PrescriptionEntity;
import com.javasoft.repository.PrescriptionRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final ObjectMapper objectMapper;
    private final AuditLogService auditLogService;
    private final SyncVersionService syncVersionService;

    @Transactional
    public String savePrescription(PrescriptionDto dto, String actorEmail) {
        if (dto.getId() == null || dto.getId().isBlank()) {
            dto.setId("RX-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        PrescriptionEntity saved = prescriptionRepository.save(
                objectMapper.convertValue(dto, PrescriptionEntity.class));
        auditLogService.log(actorEmail, "prescription", saved.getId(), "CREATE",
                "Saved prescription for patient " + saved.getPatientId());
        syncVersionService.bumpVersion();
        return saved.getId();
    }
}