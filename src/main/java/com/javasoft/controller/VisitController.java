package com.javasoft.controller;

import com.javasoft.dto.VisitDto;
import com.javasoft.request.IdResponse;
import com.javasoft.service.VisitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/visits")
@RequiredArgsConstructor
public class VisitController {

    private final VisitService visitService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public ResponseEntity<IdResponse> saveVisit(
            @Valid @RequestBody VisitDto request,
            Authentication authentication) {
        String id = visitService.saveVisit(request, authentication.getName());
        return ResponseEntity.ok(new IdResponse(id));
    }

    @DeleteMapping("/{visitId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public ResponseEntity<Void> deleteVisit(
            @PathVariable String visitId,
            Authentication authentication) {
        visitService.deleteVisit(visitId, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}