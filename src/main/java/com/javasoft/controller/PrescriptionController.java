package com.javasoft.controller;

import com.javasoft.dto.PrescriptionDto;
import com.javasoft.request.IdResponse;
import com.javasoft.service.PrescriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public ResponseEntity<IdResponse> savePrescription(
            @Valid @RequestBody PrescriptionDto request,
            Authentication authentication) {
        String id = prescriptionService.savePrescription(request, authentication.getName());
        return ResponseEntity.ok(new IdResponse(id));
    }
}