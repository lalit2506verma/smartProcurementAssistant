package com.personal.smartProcurementAssistant.modal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="vendors")
@Data @NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vendor {

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @Column(nullable=false)
    private String name;

    @Column(nullable=false, unique=true)
    private String legalName;

    private String category;

    private String contactEmail;

    private String contactPhone;

    private String address;

    @Column(precision = 5, scale = 2)
    private BigDecimal onTimeRate;

    private Integer avgDeliveryDays;

    @Column(precision = 5, scale = 2)
    private BigDecimal avgUnitPrice;

    @Column(precision = 5, scale = 2)
    private BigDecimal vendorScore;

    @Column(nullable = false)
    private boolean active = true;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


}
