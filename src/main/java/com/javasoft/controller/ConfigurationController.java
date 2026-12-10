package com.javasoft.controller;

import com.javasoft.dto.ConfigurationDto;
import com.javasoft.dto.ConfigurationUpdateRequest;
import com.javasoft.service.ConfigurationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/configuration")
@RequiredArgsConstructor
public class ConfigurationController {

    private final ConfigurationService configurationService;

    @GetMapping
    public ResponseEntity<ConfigurationDto> getConfiguration() {
        return ResponseEntity.ok(configurationService.getConfiguration());
    }

    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ConfigurationDto> saveConfiguration(
            @Valid @RequestBody ConfigurationUpdateRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(
                configurationService.saveConfiguration(request, authentication.getName()));
    }
}