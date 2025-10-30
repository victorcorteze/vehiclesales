package com.example.vehiclesales.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public class CreateReservationRequest {
    @NotNull
    public UUID vehicleId;
    @NotNull
    public UUID buyerId;
    public BigDecimal amount; // optional: validated against vehicle.price on server
    public Integer holdMinutes = 60;
}