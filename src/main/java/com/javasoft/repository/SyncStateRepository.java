package com.javasoft.repository;

import com.javasoft.entity.SyncStateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SyncStateRepository extends JpaRepository<SyncStateEntity, Integer> {}
