package com.javasoft.controller;

import com.javasoft.dto.ClientAuditLogRequest;
import com.javasoft.service.AuditLogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/audit-logs")
@RequiredArgsConstructor
public class AuditLogController {

    private final AuditLogService auditLogService;

    @PostMapping
    public ResponseEntity<Void> recordClientAuditLog(
            @Valid @RequestBody ClientAuditLogRequest request,
            Authentication authentication) {
        auditLogService.recordClientEvent(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}