package com.javasoft.repository;

import com.javasoft.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<AppointmentEntity, String> {
    void deleteByPatientId(String patientId);
    long deleteByIsDemoTrue();
}