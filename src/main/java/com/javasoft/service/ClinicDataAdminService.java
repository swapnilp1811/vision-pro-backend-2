// service/ClinicDataAdminService.java
package com.javasoft.service;

import com.javasoft.entity.*;
import com.javasoft.repository.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class ClinicDataAdminService {

    private final PatientRepository patientRepository;
    private final VisitRepository visitRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final DiagnosticReportRepository reportRepository;
    private final AppointmentRepository appointmentRepository;
    private final InvoiceRepository invoiceRepository;
    private final MedicineRepository medicineRepository;
    private final UnassignedImageRepository imageRepository;
    private final ClinicConfigurationRepository configRepository;
    private final ClinicSyncService clinicSyncService;
    private final ConfigurationService configurationService;
    private final AuditLogService auditLogService;
    private final SyncVersionService syncVersionService;
    private final ObjectMapper objectMapper;

    @Transactional
    public void seedDemoData(String actorEmail) {
        String today = LocalDate.now().toString();
        patientRepository.save(PatientEntity.builder()
                .id("DEMO-PAT-1")
                .name("Ramesh Kulkarni")
                .age(64)
                .gender("Male")
                .contact("+91 98201 11223")
                .lastVisit(today)
                .status("Waiting")
                .medicalHistory(List.of("Type 2 Diabetes", "Hypertension"))
                .isDemo(true)
                .build());

        medicineRepository.save(MedicineEntity.builder()
                .name("Moxifloxacin 0.5% Eye Drops")
                .stock(45)
                .type("Eye Drops")
                .expiryDate("2027-06-30")
                .isDemo(true)
                .build());

        updateDemoFlag(true);
        auditLogService.log(actorEmail, "configuration", "demo-seed", "CREATE", "Loaded sample demo records");
        syncVersionService.bumpVersion();
    }

    @Transactional
    public int clearDemoData(boolean clearAllRecords, String actorEmail) {
        long count = 0;
        if (clearAllRecords) {
            count += visitRepository.count() + prescriptionRepository.count()
                    + reportRepository.count() + appointmentRepository.count()
                    + invoiceRepository.count() + medicineRepository.count()
                    + imageRepository.count() + patientRepository.count();
            visitRepository.deleteAll();
            prescriptionRepository.deleteAll();
            reportRepository.deleteAll();
            appointmentRepository.deleteAll();
            invoiceRepository.deleteAll();
            medicineRepository.deleteAll();
            imageRepository.deleteAll();
            patientRepository.deleteAll();
        } else {
            count += visitRepository.deleteByIsDemoTrue();
            count += prescriptionRepository.deleteByIsDemoTrue();
            count += reportRepository.deleteByIsDemoTrue();
            count += appointmentRepository.deleteByIsDemoTrue();
            count += invoiceRepository.deleteByIsDemoTrue();
            count += medicineRepository.deleteByIsDemoTrue();
            count += imageRepository.deleteByIsDemoTrue();
            var demoPatients = patientRepository.findByIsDemoTrue();
            count += demoPatients.size();
            patientRepository.deleteAll(demoPatients);
        }

        updateDemoFlag(false);
        auditLogService.log(actorEmail, "configuration", "clear-data", "RESET",
                clearAllRecords ? "Cleared all clinic records" : "Cleared demo records");
        syncVersionService.bumpVersion();
        return (int) count;
    }

    public Map<String, Object> exportBackupSnapshot(String actorEmail) {
        Map<String, Object> snapshot = objectMapper.convertValue(
                clinicSyncService.getFullSnapshot(), new TypeReference<>() {});
        Map<String, Object> export = new LinkedHashMap<>(snapshot);
        export.put("exportedAt", Instant.now().toString());
        export.put("exportedBy", actorEmail);
        auditLogService.log(actorEmail, "configuration", "backup", "EXPORT", "Exported full clinic JSON backup");
        return export;
    }

    private void updateDemoFlag(boolean present) {
        Map<String, Object> cfg = new LinkedHashMap<>(configurationService.getConfigurationMap());
        cfg.put("isDemoDataPresent", present);
        configRepository.save(new ClinicConfigurationEntity(1, cfg));
    }
}