package com.javasoft.controller;

import com.javasoft.dto.DiagnosticReportRequest;
import com.javasoft.request.IdResponse;
import com.javasoft.service.DiagnosticReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class DiagnosticReportController {

    private final DiagnosticReportService diagnosticReportService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    public ResponseEntity<IdResponse> saveDiagnosticReport(
            @Valid @RequestBody DiagnosticReportRequest request,
            Authentication authentication) {
        String id = diagnosticReportService.saveReport(request, authentication.getName());
        return ResponseEntity.ok(new IdResponse(id));
    }
}