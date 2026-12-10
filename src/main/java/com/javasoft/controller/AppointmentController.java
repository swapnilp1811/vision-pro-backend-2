package com.javasoft.controller;

import com.javasoft.dto.AppointmentDto;
import com.javasoft.request.IdResponse;
import com.javasoft.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    public ResponseEntity<IdResponse> saveAppointment(
            @Valid @RequestBody AppointmentDto request,
            Authentication authentication) {
        String id = appointmentService.saveAppointment(request, authentication.getName());
        return ResponseEntity.ok(new IdResponse(id));
    }

    @DeleteMapping("/{appointmentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    public ResponseEntity<Void> deleteAppointment(
            @PathVariable String appointmentId,
            Authentication authentication) {
        appointmentService.deleteAppointment(appointmentId, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}