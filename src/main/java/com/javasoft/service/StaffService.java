package com.javasoft.service;

import com.javasoft.request.StaffUpsertRequest;
import com.javasoft.request.StaffUserDto;
import com.javasoft.entity.StaffUserEntity;
import com.javasoft.repository.StaffUserRepository;
import java.time.Instant;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class StaffService {

    private final StaffUserRepository staffUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditLogService auditLogService;
    private final SyncVersionService syncVersionService;

    public List<StaffUserDto> listAllStaff() {
        return staffUserRepository.findAll().stream().map(AuthService::toDto).toList();
    }

    @Transactional
    public StaffUserDto upsertStaffMember(StaffUpsertRequest request, String actorEmail) {
        String email = request.getEmail().trim().toLowerCase();
        Instant now = Instant.now();

        StaffUserEntity entity = staffUserRepository.findByEmailIgnoreCase(email).orElse(null);
        boolean isNew = entity == null;

        if (isNew) {
            if (request.getPassword() == null || request.getPassword().trim().length() < 8) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "An initial password of at least 8 characters is required for new staff.");
            }
            entity = StaffUserEntity.builder()
                    .id(email)
                    .email(email)
                    .createdAt(now)
                    .addedBy(actorEmail)
                    .build();
        }

        entity.setName(request.getName().trim());
        entity.setRole(request.getRole().trim().toLowerCase());
        entity.setActive(request.getActive());
        entity.setUpdatedAt(now);

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            entity.setPasswordHash(passwordEncoder.encode(request.getPassword().trim()));
        }

        StaffUserEntity saved = staffUserRepository.save(entity);
        auditLogService.log(actorEmail, "staff", saved.getId(), isNew ? "CREATE" : "UPDATE",
                (isNew ? "Added" : "Updated") + " staff " + saved.getEmail() + " (" + saved.getRole() + ")");
        syncVersionService.bumpVersion();
        return AuthService.toDto(saved);
    }

    @Transactional
    public void removeStaffMember(String staffId, String actorEmail) {
        if (staffId.equalsIgnoreCase(actorEmail)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "You cannot remove your own active account.");
        }
        staffUserRepository.deleteById(staffId.toLowerCase());
        auditLogService.log(actorEmail, "staff", staffId, "DELETE", "Removed staff account " + staffId);
        syncVersionService.bumpVersion();
    }
}