package com.javasoft.repository;

import com.javasoft.entity.PrescriptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionRepository extends JpaRepository<PrescriptionEntity, String> {
    List<PrescriptionEntity> findByPatientId(String patientId);
    void deleteByPatientId(String patientId);
    long deleteByIsDemoTrue();
}