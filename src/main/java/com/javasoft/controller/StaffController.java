package com.javasoft.controller;

import com.javasoft.request.StaffUpsertRequest; // { email, name, role, active, password (optional) }
import com.javasoft.request.StaffUserDto;
import com.javasoft.service.StaffService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<StaffUserDto>> listStaff() {
        return ResponseEntity.ok(staffService.listAllStaff());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<StaffUserDto> upsertStaff(
            @Valid @RequestBody StaffUpsertRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(staffService.upsertStaffMember(request, authentication.getName()));
    }

    @DeleteMapping("/{staffId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> removeStaff(
            @PathVariable String staffId,
            Authentication authentication) {
        staffService.removeStaffMember(staffId, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}