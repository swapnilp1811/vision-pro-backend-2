package com.javasoft.service;

import com.javasoft.dto.*;
import com.javasoft.entity.StaffUserEntity;
import com.javasoft.repository.StaffUserRepository;
import com.javasoft.request.*;
import com.javasoft.security.JwtService;
import java.time.Instant;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private static final Set<String> ALLOWED_ROLES = Set.of("admin", "doctor", "receptionist", "billing");

    private final StaffUserRepository staffUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuditLogService auditLogService;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        if (staffUserRepository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An account with this email already exists.");
        }

        boolean isFirstUser = staffUserRepository.count() == 0;
        String requestedRole = request.getRole().trim().toLowerCase();
        if (!ALLOWED_ROLES.contains(requestedRole)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid staff role.");
        }

        // First registered user becomes the active Clinic Owner/Admin.
        // Subsequent self-signups start pending Admin activation so unverified callers cannot self-grant Admin.
        String assignedRole = isFirstUser ? "admin" : ("admin".equals(requestedRole) ? "receptionist" : requestedRole);
        boolean active = isFirstUser;

        Instant now = Instant.now();
        StaffUserEntity saved = staffUserRepository.save(StaffUserEntity.builder()
                .id(email)
                .email(email)
                .name(request.getName().trim())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .role(assignedRole)
                .active(active)
                .addedBy(isFirstUser ? "self-bootstrap" : "self-signup")
                .createdAt(now)
                .updatedAt(now)
                .build());

        auditLogService.log(email, "staff", saved.getId(), "CREATE",
                "Registered staff account: " + saved.getName() + " (" + assignedRole + ")");

        StaffUserDto dto = toDto(saved);
        if (active) {
            return AuthResponse.builder()
                    .token(jwtService.generateToken(saved))
                    .authorized(true)
                    .staffUser(dto)
                    .message("Clinic Admin account created.")
                    .build();
        }

        return AuthResponse.builder()
                .token(null)
                .authorized(false)
                .staffUser(dto)
                .message("Account created. Ask your Clinic Admin to activate your account under Settings -> Staff.")
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        StaffUserEntity staff = staffUserRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password."));

        if (!passwordEncoder.matches(request.getPassword(), staff.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password.");
        }

        if (!Boolean.TRUE.equals(staff.getActive())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "Your account is pending activation or has been suspended by the Clinic Admin.");
        }

        return AuthResponse.builder()
                .token(jwtService.generateToken(staff))
                .authorized(true)
                .staffUser(toDto(staff))
                .build();
    }

    public AuthSessionResponse getCurrentSession(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication required.");
        }
        return staffUserRepository.findByEmailIgnoreCase(authentication.getName())
                .filter(staff -> Boolean.TRUE.equals(staff.getActive()))
                .map(staff -> AuthSessionResponse.builder()
                        .authorized(true)
                        .staffUser(toDto(staff))
                        .build())
                .orElse(AuthSessionResponse.builder().authorized(false).staffUser(null).build());
    }

    public void logout(String authHeader) {
        // Stateless JWT: client drops in-memory token. Add token denylist here if stateful revocation is needed.
    }

    public static StaffUserDto toDto(StaffUserEntity e) {
        return StaffUserDto.builder()
                .id(e.getId())
                .email(e.getEmail())
                .name(e.getName())
                .role(e.getRole())
                .active(Boolean.TRUE.equals(e.getActive()))
                .addedBy(e.getAddedBy())
                .createdAt(e.getCreatedAt() != null ? e.getCreatedAt().toString() : null)
                .updatedAt(e.getUpdatedAt() != null ? e.getUpdatedAt().toString() : null)
                .build();
    }
}