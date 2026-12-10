// entity/ClinicConfigurationEntity.java
package com.javasoft.entity;

import jakarta.persistence.*;
import java.util.Map;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "clinic_configuration")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ClinicConfigurationEntity {
    @Id
    private Integer id = 1;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json", nullable = false)
    private Map<String, Object> payload;
}