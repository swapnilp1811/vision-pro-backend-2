package com.javasoft.repository;

import com.javasoft.entity.VisitEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VisitRepository extends JpaRepository<VisitEntity, String> {
    List<VisitEntity> findByPatientId(String patientId);
    void deleteByPatientId(String patientId);
    long deleteByIsDemoTrue();
}