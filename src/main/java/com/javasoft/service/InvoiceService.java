// service/InvoiceService.java
package com.javasoft.service;

import com.javasoft.dto.InvoiceDto;
import com.javasoft.entity.InvoiceEntity;
import com.javasoft.repository.InvoiceRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final ObjectMapper objectMapper;
    private final AuditLogService auditLogService;
    private final SyncVersionService syncVersionService;

    @Transactional
    public String saveInvoice(InvoiceDto dto, String actorEmail) {
        if (dto.getId() == null || dto.getId().isBlank()) {
            dto.setId("INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        InvoiceEntity saved = invoiceRepository.save(objectMapper.convertValue(dto, InvoiceEntity.class));
        auditLogService.log(actorEmail, "invoice", saved.getId(), "UPDATE",
                "Saved invoice " + saved.getId() + " (" + saved.getStatus() + ")");
        syncVersionService.bumpVersion();
        return saved.getId();
    }

    @Transactional
    public void deleteInvoice(String invoiceId, String actorEmail) {
        invoiceRepository.deleteById(invoiceId);
        auditLogService.log(actorEmail, "invoice", invoiceId, "DELETE", "Deleted invoice " + invoiceId);
        syncVersionService.bumpVersion();
    }
}