package com.javasoft.service;

import com.javasoft.dto.ConfigurationDto;
import com.javasoft.dto.ConfigurationUpdateRequest;
import com.javasoft.entity.ClinicConfigurationEntity;
import com.javasoft.repository.ClinicConfigurationRepository;
import java.util.LinkedHashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class ConfigurationService {

    private final ClinicConfigurationRepository configRepository;
    private final ObjectMapper objectMapper;
    private final AuditLogService auditLogService;
    private final SyncVersionService syncVersionService;

    public Map<String, Object> getConfigurationMap() {
        return configRepository.findById(1)
                .map(ClinicConfigurationEntity::getPayload)
                .orElseGet(this::defaultConfigurationMap);
    }

    public ConfigurationDto getConfiguration() {
        return objectMapper.convertValue(getConfigurationMap(), ConfigurationDto.class);
    }

    @Transactional
    public ConfigurationDto saveConfiguration(ConfigurationUpdateRequest request, String actorEmail) {
        Map<String, Object> map = objectMapper.convertValue(request, new TypeReference<>() {});
        map.remove("auditSummary");
        configRepository.save(new ClinicConfigurationEntity(1, map));

        String summary = request.getAuditSummary() != null
                ? request.getAuditSummary()
                : "Updated clinic profile and configuration";
        auditLogService.log(actorEmail, "configuration", "clinic", "UPDATE", summary);
        syncVersionService.bumpVersion();
        return objectMapper.convertValue(map, ConfigurationDto.class);
    }

    private Map<String, Object> defaultConfigurationMap() {
        Map<String, Object> clinicInfo = new LinkedHashMap<>();
        clinicInfo.put("name", "Netra Jyoti Eye Care");
        clinicInfo.put("doctorName", "Dr. Arjun Gupta");
        clinicInfo.put("qualifications", "MBBS, MS (Ophthalmology)");
        clinicInfo.put("registrationNumber", "");
        clinicInfo.put("address", "Plot 45, MG Road, Indiranagar, Bangalore - 560038");
        clinicInfo.put("phone", "+91 98765 43210");
        clinicInfo.put("timings", "9:00 AM - 7:00 PM (Mon-Sat)");
        clinicInfo.put("doctorImage", "");
        clinicInfo.put("doctorSignature", "");

        Map<String, Object> printMargins = Map.of(
                "top", "20mm", "bottom", "20mm", "left", "20mm", "right", "20mm");

        Map<String, Object> root = new LinkedHashMap<>();
        root.put("clinicInfo", clinicInfo);
        root.put("printMargins", printMargins);
        root.put("useCompactUI", false);
        root.put("onboardingCompleted", false);
        root.put("isDemoDataPresent", false);
        return root;
    }
}