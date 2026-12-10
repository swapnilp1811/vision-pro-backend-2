package com.javasoft.controller;

import com.javasoft.request.IdResponse;
import com.javasoft.dto.PatientRequest;
import com.javasoft.dto.PatientStatusUpdateRequest;
import com.javasoft.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    public ResponseEntity<IdResponse> createPatient(
            @Valid @RequestBody PatientRequest request,
            Authentication authentication) {
        String id = patientService.createPatient(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(new IdResponse(id));
    }

    @PutMapping("/{patientId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    public ResponseEntity<IdResponse> updatePatient(
            @PathVariable String patientId,
            @Valid @RequestBody PatientRequest request,
            Authentication authentication) {
        patientService.updatePatient(patientId, request, authentication.getName());
        return ResponseEntity.ok(new IdResponse(patientId));
    }

    @PatchMapping("/{patientId}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST', 'BILLING')")
    public ResponseEntity<Void> updateQueueStatus(
            @PathVariable String patientId,
            @Valid @RequestBody PatientStatusUpdateRequest request,
            Authentication authentication) {
        patientService.updateQueueStatus(patientId, request.getStatus(), authentication.getName());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{patientId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public ResponseEntity<Void> deletePatient(
            @PathVariable String patientId,
            Authentication authentication) {
        patientService.deletePatientCascade(patientId, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}