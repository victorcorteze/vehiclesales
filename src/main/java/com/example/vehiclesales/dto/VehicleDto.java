package com.example.vehiclesales.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class VehicleDto {
    public UUID vehicleId;
    public String brand;
    public String model;
    public Integer year;
    public String color;
    public BigDecimal price;

    public String status;
    public Instant reservedUntil;
}