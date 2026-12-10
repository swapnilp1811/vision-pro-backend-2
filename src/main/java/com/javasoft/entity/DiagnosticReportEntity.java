// entity/DiagnosticReportEntity.java
package com.javasoft.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "diagnostic_reports")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DiagnosticReportEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String patientId;

    @Column(nullable = false)
    private String date;

    @Column(nullable = false)
    private String type; // OCT | Visual Field | Fundus Photo | Topography | Other

    @Column(columnDefinition = "TEXT")
    private String summary;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String imageUrl;

    private String sourceDevice;

    @Builder.Default
    private Boolean isDemo = false;
}