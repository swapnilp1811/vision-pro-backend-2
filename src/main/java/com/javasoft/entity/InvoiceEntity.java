// entity/InvoiceEntity.java
package com.javasoft.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.Map;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "invoices")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class InvoiceEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String patientId;

    @Column(nullable = false)
    private String patientName;

    @Column(nullable = false)
    private String date;

    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "json")
    private List<Map<String, Object>> items;

    private Double subtotal;
    private Double tax;
    private Double discount;
    private Double total;
    private String status;
    private String paymentMethod;

    @Builder.Default
    private Boolean isDemo = false;
}