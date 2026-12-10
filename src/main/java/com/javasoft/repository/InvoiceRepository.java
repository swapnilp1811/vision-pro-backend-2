package com.javasoft.repository;

import com.javasoft.entity.InvoiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<InvoiceEntity, String> {
    void deleteByPatientId(String patientId);
    long deleteByIsDemoTrue();
}