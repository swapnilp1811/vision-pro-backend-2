package com.javasoft.repository;

import com.javasoft.entity.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientRepository extends JpaRepository<PatientEntity, String> {
    List<PatientEntity> findByIsDemoTrue();
}