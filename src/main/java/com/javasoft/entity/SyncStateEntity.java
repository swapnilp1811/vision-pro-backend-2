// entity/SyncStateEntity.java
package com.javasoft.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sync_state")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class SyncStateEntity {
    @Id
    private Integer id = 1;

    @Column(nullable = false)
    private Long version = 1L;
}