// service/DiagnosticReportService.java
package com.javasoft.service;

import com.javasoft.dto.DiagnosticReportRequest;
import com.javasoft.entity.DiagnosticReportEntity;
import com.javasoft.repository.DiagnosticReportRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class DiagnosticReportService {

    private final DiagnosticReportRepository reportRepository;
    private final ObjectMapper objectMapper;
    private final AuditLogService auditLogService;
    private final SyncVersionService syncVersionService;

    @Transactional
    public String saveReport(DiagnosticReportRequest dto, String actorEmail) {
        if (dto.getId() == null || dto.getId().isBlank()) {
            dto.setId("REP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        DiagnosticReportEntity saved = reportRepository.save(
                objectMapper.convertValue(dto, DiagnosticReportEntity.class));
        auditLogService.log(actorEmail, "report", saved.getId(), "CREATE",
                "Saved " + saved.getType() + " report for patient " + saved.getPatientId());
        syncVersionService.bumpVersion();
        return saved.getId();
    }
}