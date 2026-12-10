// entity/UnassignedImageEntity.java
package com.javasoft.entity;

import jakarta.persistence.*;
import java.util.Map;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "unassigned_images")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UnassignedImageEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String timestamp;

    @Column(nullable = false)
    private String sourceDevice;

    private String reportType;

    @Lob
    @Column(columnDefinition = "LONGTEXT", nullable = false)
    private String imageUrl;

    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "json")
    private Map<String, Object> metadata;

    @Builder.Default
    private Boolean isDemo = false;
}