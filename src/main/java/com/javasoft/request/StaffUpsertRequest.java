package com.javasoft.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

@Data
public class StaffUpsertRequest {
    @NotBlank
    @Email
    private String email;
    @NotBlank private String name;
    @NotBlank private String role;
    @NotNull
    private Boolean active;
    private String password; // optional on updates
}