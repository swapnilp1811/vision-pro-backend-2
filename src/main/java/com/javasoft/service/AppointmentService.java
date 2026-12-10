// service/AppointmentService.java
package com.javasoft.service;

import com.javasoft.dto.AppointmentDto;
import com.javasoft.entity.AppointmentEntity;
import com.javasoft.repository.AppointmentRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final ObjectMapper objectMapper;
    private final AuditLogService auditLogService;
    private final SyncVersionService syncVersionService;

    @Transactional
    public String saveAppointment(AppointmentDto dto, String actorEmail) {
        if (dto.getId() == null || dto.getId().isBlank()) {
            dto.setId("APT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        AppointmentEntity saved = appointmentRepository.save(
                objectMapper.convertValue(dto, AppointmentEntity.class));
        auditLogService.log(actorEmail, "appointment", saved.getId(), "UPDATE",
                "Saved appointment for " + saved.getPatientName() + " on " + saved.getDate());
        syncVersionService.bumpVersion();
        return saved.getId();
    }

    @Transactional
    public void deleteAppointment(String appointmentId, String actorEmail) {
        appointmentRepository.deleteById(appointmentId);
        auditLogService.log(actorEmail, "appointment", appointmentId, "DELETE",
                "Deleted appointment " + appointmentId);
        syncVersionService.bumpVersion();
    }
}