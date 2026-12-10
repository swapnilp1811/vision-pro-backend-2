// service/ImagingService.java
package com.javasoft.service;

import com.javasoft.dto.UploadUnassignedImageRequest;
import com.javasoft.entity.DiagnosticReportEntity;
import com.javasoft.entity.UnassignedImageEntity;
import com.javasoft.repository.DiagnosticReportRepository;
import com.javasoft.repository.UnassignedImageRepository;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ImagingService {

    private final UnassignedImageRepository imageRepository;
    private final DiagnosticReportRepository reportRepository;
    private final AuditLogService auditLogService;
    private final SyncVersionService syncVersionService;

    @Transactional
    public String uploadUnassignedImage(UploadUnassignedImageRequest req, String actorEmail) {
        String id = "IMG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        imageRepository.save(UnassignedImageEntity.builder()
                .id(id)
                .timestamp(Instant.now().toString())
                .sourceDevice(req.getSourceDevice())
                .reportType(req.getReportType() != null ? req.getReportType() : "Other")
                .imageUrl(req.getImageUrl())
                .isDemo(false)
                .build());
        auditLogService.log(actorEmail, "imaging", id, "CREATE", "Uploaded scan from " + req.getSourceDevice());
        syncVersionService.bumpVersion();
        return id;
    }

    @Transactional
    public String assignImageToPatient(String imageId, String patientId, String summary, String actorEmail) {
        UnassignedImageEntity img = imageRepository.findById(imageId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Scan not found."));

        String reportId = "REP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        reportRepository.save(DiagnosticReportEntity.builder()
                .id(reportId)
                .patientId(patientId)
                .date(LocalDate.now().toString())
                .type(img.getReportType() != null ? img.getReportType() : "Other")
                .summary(summary != null ? summary : "")
                .imageUrl(img.getImageUrl())
                .sourceDevice(img.getSourceDevice())
                .isDemo(false)
                .build());

        imageRepository.deleteById(imageId);
        auditLogService.log(actorEmail, "imaging", reportId, "ASSIGN",
                "Assigned scan " + imageId + " to patient " + patientId);
        syncVersionService.bumpVersion();
        return reportId;
    }

    @Transactional
    public void deleteUnassignedImage(String imageId, String actorEmail) {
        imageRepository.deleteById(imageId);
        auditLogService.log(actorEmail, "imaging", imageId, "DELETE", "Deleted unassigned scan " + imageId);
        syncVersionService.bumpVersion();
    }
}