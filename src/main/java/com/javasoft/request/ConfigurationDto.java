package com.javasoft.request;

import lombok.Data;

import java.util.Map;

@Data
public class ConfigurationDto {
    private Map<String, Object> clinicInfo;
    private Map<String, Object> printMargins;
    private boolean useCompactUI;
    private Boolean onboardingCompleted;
    private Boolean isDemoDataPresent;
}