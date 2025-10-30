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
@Table(name = "reservations")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Reservation {
    @Id
    private UUID id;

    private UUID vehicleId;
    private UUID buyerId;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

    private BigDecimal amount;
    private String paymentCode;
    private Instant createdAt;
    private Instant expiresAt;
    private Instant paidAt;
    private String pspReference;

}