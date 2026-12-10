package com.javasoft.controller;

import com.javasoft.dto.ClearDemoDataRequest;
import com.javasoft.service.ClinicDataAdminService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ClinicDataAdminController {

    private final ClinicDataAdminService clinicDataAdminService;

    @PostMapping("/data/seed-demo")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> seedDemoData(Authentication authentication) {
        clinicDataAdminService.seedDemoData(authentication.getName());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/data/clear-demo")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Integer>> clearDemoData(
            @RequestBody(required = false) ClearDemoDataRequest request,
            Authentication authentication) {
        boolean clearAll = request != null && Boolean.TRUE.equals(request.getClearAllRecords());
        int deletedCount = clinicDataAdminService.clearDemoData(clearAll, authentication.getName());
        return ResponseEntity.ok(Map.of("deletedCount", deletedCount));
    }

    @GetMapping("/backup/export")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> exportBackup(Authentication authentication) {
        return ResponseEntity.ok(clinicDataAdminService.exportBackupSnapshot(authentication.getName()));
    }
}