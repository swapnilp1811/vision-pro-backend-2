package com.javasoft.repository;

import com.javasoft.entity.MedicineEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicineRepository extends JpaRepository<MedicineEntity, Long> {
    long deleteByIsDemoTrue();
}