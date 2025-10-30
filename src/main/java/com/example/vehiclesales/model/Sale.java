package com.example.vehiclesales.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "sales")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Sale {
    @Id
    private UUID id;

    private UUID vehicleId;
    private UUID buyerId;
    private UUID reservationId;
    private BigDecimal salePrice;

    @Enumerated(EnumType.STRING)
    private SaleStatus status;

    private String docsUrl;
    private Instant createdAt;
    private Instant completedAt;

}