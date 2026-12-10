package com.javasoft.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class InvoiceDto {
    private String id;
    @NotBlank
    private String patientId;
    @NotBlank
    private String patientName;
    @NotBlank
    private String date;
    private List<Map<String, Object>> items;
    private Double subtotal;
    private Double tax;
    private Double discount;
    private Double total;
    private String status;
    private String paymentMethod;
    private Boolean isDemo;
}