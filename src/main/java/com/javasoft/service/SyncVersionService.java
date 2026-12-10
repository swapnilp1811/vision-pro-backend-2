package com.javasoft.service;

import com.javasoft.entity.SyncStateEntity;
import com.javasoft.repository.SyncStateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SyncVersionService {

    private final SyncStateRepository syncStateRepository;

    public long getCurrentVersion() {
        return syncStateRepository.findById(1).map(SyncStateEntity::getVersion).orElse(1L);
    }

    @Transactional
    public long bumpVersion() {
        SyncStateEntity state = syncStateRepository.findById(1)
                .orElseGet(() -> new SyncStateEntity(1, 1L));
        state.setVersion(state.getVersion() + 1L);
        return syncStateRepository.save(state).getVersion();
    }
}