package com.javasoft.repository;

import com.javasoft.entity.DiagnosticReportEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DiagnosticReportRepository extends JpaRepository<DiagnosticReportEntity, String> {
    List<DiagnosticReportEntity> findByPatientId(String patientId);
    void deleteByPatientId(String patientId);
    long deleteByIsDemoTrue();
}