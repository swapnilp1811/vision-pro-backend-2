package com.javasoft.controller;

import com.javasoft.dto.MedicineDto;
import com.javasoft.service.MedicineService;
import jakarta.validation.Valid;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineService medicineService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'BILLING')")
    public ResponseEntity<Map<String, Long>> saveMedicine(
            @Valid @RequestBody MedicineDto request,
            Authentication authentication) {
        Long id = medicineService.saveMedicine(request, authentication.getName());
        return ResponseEntity.ok(Map.of("id", id));
    }

    @DeleteMapping("/{medicineId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'BILLING')")
    public ResponseEntity<Void> deleteMedicine(
            @PathVariable Long medicineId,
            Authentication authentication) {
        medicineService.deleteMedicine(medicineId, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}