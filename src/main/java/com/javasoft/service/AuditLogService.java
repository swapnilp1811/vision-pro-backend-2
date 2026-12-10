package com.javasoft.service;

import com.javasoft.dto.ClientAuditLogRequest;
import com.javasoft.entity.AuditLogEntity;
import com.javasoft.entity.StaffUserEntity;
import com.javasoft.repository.AuditLogRepository;
import com.javasoft.repository.StaffUserRepository;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;
    private final StaffUserRepository staffUserRepository;
    private final SyncVersionService syncVersionService;

    @Transactional
    public void log(String actorEmail, String entityType, String entityId, String action, String summary) {
        String role = staffUserRepository.findByEmailIgnoreCase(actorEmail)
                .map(StaffUserEntity::getRole)
                .orElse(null);

        auditLogRepository.save(AuditLogEntity.builder()
                .timestamp(Instant.now().toString())
                .actorEmail(actorEmail)
                .actorRole(role)
                .entityType(entityType)
                .entityId(entityId)
                .action(action)
                .summary(summary)
                .build());
    }

    @Transactional
    public void recordClientEvent(ClientAuditLogRequest request, String actorEmail) {
        log(actorEmail, request.getEntityType(), request.getEntityId(), request.getAction(), request.getSummary());
        syncVersionService.bumpVersion();
    }
}