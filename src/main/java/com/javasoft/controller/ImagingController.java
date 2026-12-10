package com.javasoft.controller;

import com.javasoft.dto.AssignImageRequest;
import com.javasoft.dto.UploadUnassignedImageRequest;
import com.javasoft.request.IdResponse;
import com.javasoft.service.ImagingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/images/unassigned")
@RequiredArgsConstructor
public class ImagingController {

    private final ImagingService imagingService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    public ResponseEntity<IdResponse> uploadUnassignedImage(
            @Valid @RequestBody UploadUnassignedImageRequest request,
            Authentication authentication) {
        String id = imagingService.uploadUnassignedImage(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(new IdResponse(id));
    }

    @PostMapping("/{imageId}/assign")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    public ResponseEntity<IdResponse> assignImageToPatient(
            @PathVariable String imageId,
            @Valid @RequestBody AssignImageRequest request,
            Authentication authentication) {
        String reportId = imagingService.assignImageToPatient(
                imageId, request.getPatientId(), request.getSummary(), authentication.getName());
        return ResponseEntity.ok(new IdResponse(reportId));
    }

    @DeleteMapping("/{imageId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    public ResponseEntity<Void> deleteUnassignedImage(
            @PathVariable String imageId,
            Authentication authentication) {
        imagingService.deleteUnassignedImage(imageId, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}