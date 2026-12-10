package com.javasoft.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UploadUnassignedImageRequest {
    @NotBlank
    private String imageUrl;
    @NotBlank
    private String sourceDevice;
    private String reportType;
}