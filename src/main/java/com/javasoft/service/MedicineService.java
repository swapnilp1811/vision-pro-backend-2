// service/MedicineService.java
package com.javasoft.service;

import com.javasoft.dto.MedicineDto;
import com.javasoft.entity.MedicineEntity;
import com.javasoft.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MedicineService {

    private final MedicineRepository medicineRepository;
    private final AuditLogService auditLogService;
    private final SyncVersionService syncVersionService;

    @Transactional
    public Long saveMedicine(MedicineDto dto, String actorEmail) {
        MedicineEntity entity = (dto.getId() != null)
                ? medicineRepository.findById(dto.getId()).orElse(new MedicineEntity())
                : new MedicineEntity();
        entity.setName(dto.getName().trim());
        entity.setStock(dto.getStock());
        entity.setType(dto.getType());
        entity.setExpiryDate(dto.getExpiryDate());
        if (dto.getIsDemo() != null) entity.setIsDemo(dto.getIsDemo());

        MedicineEntity saved = medicineRepository.save(entity);
        auditLogService.log(actorEmail, "medicine", String.valueOf(saved.getId()), "UPDATE",
                "Saved medicine " + saved.getName() + " (stock: " + saved.getStock() + ")");
        syncVersionService.bumpVersion();
        return saved.getId();
    }

    @Transactional
    public void deleteMedicine(Long medicineId, String actorEmail) {
        medicineRepository.deleteById(medicineId);
        auditLogService.log(actorEmail, "medicine", String.valueOf(medicineId), "DELETE",
                "Deleted medicine #" + medicineId);
        syncVersionService.bumpVersion();
    }
}