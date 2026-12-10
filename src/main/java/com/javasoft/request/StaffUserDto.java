package com.javasoft.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StaffUserDto {
    private String id;
    private String email;
    private String name;
    private String role;
    private boolean active;
    private String addedBy;
    private String createdAt;
    private String updatedAt;
}