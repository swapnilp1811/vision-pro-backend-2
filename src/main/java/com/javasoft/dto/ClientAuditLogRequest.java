package com.javasoft.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClientAuditLogRequest {
    @NotBlank private String entityType;
    @NotBlank
    private String entityId;
    @NotBlank private String action;
    @NotBlank private String summary;
}