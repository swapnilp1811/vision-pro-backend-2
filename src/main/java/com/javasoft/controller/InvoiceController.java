package com.javasoft.controller;

import com.javasoft.request.IdResponse;
import com.javasoft.dto.InvoiceDto;
import com.javasoft.service.InvoiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor
public class InvoiceController {

    private final InvoiceService invoiceService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'BILLING')")
    public ResponseEntity<IdResponse> saveInvoice(
            @Valid @RequestBody InvoiceDto request,
            Authentication authentication) {
        String id = invoiceService.saveInvoice(request, authentication.getName());
        return ResponseEntity.ok(new IdResponse(id));
    }

    @DeleteMapping("/{invoiceId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'BILLING')")
    public ResponseEntity<Void> deleteInvoice(
            @PathVariable String invoiceId,
            Authentication authentication) {
        invoiceService.deleteInvoice(invoiceId, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}