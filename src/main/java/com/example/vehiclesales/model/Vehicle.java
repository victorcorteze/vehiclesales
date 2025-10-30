package com.example.vehiclesales.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
public class Vehicle {
    @Id
    private UUID id;

    private String brand;
    private String model;
    @Column(name = "\"year\"")
    private Integer year;
    private String color;
    private BigDecimal price;
    @Column(unique = true)
    private String vin;

    @Enumerated(EnumType.STRING)
    private VehicleStatus status;

    private UUID reservationId;
    private Instant reservedUntil;

    @Version
    private Long version;

    private Instant createdAt;
    private Instant updatedAt;

    public Vehicle() {
        this.id = UUID.randomUUID();
        this.createdAt = Instant.now();
        this.status = VehicleStatus.AVAILABLE;
    }

    public Vehicle(String brand, String model, Integer year, String color, BigDecimal price, VehicleStatus status, String vin) {
        this();
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.price = price;
        this.status = status;
        this.vin = vin;
    }
}