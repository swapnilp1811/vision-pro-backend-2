// entity/PrescriptionEntity.java
package com.javasoft.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.Map;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "prescriptions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PrescriptionEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String patientId;

    @Column(nullable = false)
    private String date;

    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "json")
    private Map<String, Object> vision;

    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "json")
    private List<Map<String, Object>> medications;

    @Column(columnDefinition = "TEXT")
    private String notes;

    private String followUpDate;

    @Builder.Default
    private Boolean isDemo = false;
}