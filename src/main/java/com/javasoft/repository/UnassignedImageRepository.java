package com.javasoft.repository;

import com.javasoft.entity.UnassignedImageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UnassignedImageRepository extends JpaRepository<UnassignedImageEntity, String> {
    long deleteByIsDemoTrue();
}