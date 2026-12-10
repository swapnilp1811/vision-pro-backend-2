package com.javasoft.controller;

import com.javasoft.dto.ClinicSnapshotDto;
import com.javasoft.service.ClinicSyncService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ClinicSyncController {

    private final ClinicSyncService clinicSyncService;

    @GetMapping("/sync/version")
    public ResponseEntity<Map<String, Long>> getSyncVersion() {
        return ResponseEntity.ok(Map.of("version", clinicSyncService.getCurrentVersion()));
    }

    @GetMapping("/clinic/snapshot")
    public ResponseEntity<ClinicSnapshotDto> getClinicSnapshot() {
        return ResponseEntity.ok(clinicSyncService.getFullSnapshot());
    }
}