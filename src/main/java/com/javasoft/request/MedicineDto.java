package com.javasoft.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MedicineDto {
    private Long id;
    @NotBlank
    private String name;
    @NotNull
    @Min(0) private Integer stock;
    @NotBlank private String type;
    @NotBlank private String expiryDate;
    private Boolean isDemo;
}