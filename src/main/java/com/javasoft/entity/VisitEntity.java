// entity/VisitEntity.java
package com.javasoft.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.Map;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "visits")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VisitEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String patientId;

    @Column(nullable = false)
    private String date;

    @Column(columnDefinition = "TEXT")
    private String chiefComplaint;

    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "json")
    private Map<String, Object> visualAcuity;

    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "json")
    private Map<String, Object> iop;

    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "json")
    private Map<String, Object> refraction;

    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "json")
    private Map<String, Object> slitLampExam;

    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "json")
    private Map<String, Object> fundusExam;

    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "json")
    private List<String> assessment;

    @Column(columnDefinition = "TEXT")
    private String plan;

    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "json")
    private List<Map<String, Object>> medications;

    private String followUpDate;

    @Builder.Default
    private Boolean isDemo = false;
}