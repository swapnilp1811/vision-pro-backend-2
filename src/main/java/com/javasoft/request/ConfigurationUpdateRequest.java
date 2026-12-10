package com.javasoft.request;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ConfigurationUpdateRequest extends ConfigurationDto {
    private String auditSummary;
}