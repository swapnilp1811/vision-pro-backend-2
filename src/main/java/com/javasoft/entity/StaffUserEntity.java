// entity/StaffUserEntity.java
package com.javasoft.entity;

import jakarta.persistence.*;
import java.time.Instant;
import lombok.*;

@Entity
@Table(name = "staff_users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class StaffUserEntity {
    @Id
    private String id; // normalized lowercase email

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private String role; // admin | doctor | receptionist | billing

    @Column(nullable = false)
    private Boolean active;

    private String addedBy;
    private Instant createdAt;
    private Instant updatedAt;
}