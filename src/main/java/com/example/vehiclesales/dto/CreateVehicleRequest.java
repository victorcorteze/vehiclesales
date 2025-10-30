package com.example.vehiclesales.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class CreateVehicleRequest {
    @NotBlank
    public String brand;
    @NotBlank
    public String model;
    @NotNull
    public Integer year;
    @NotBlank
    public String color;
    @NotNull
    public BigDecimal price;
    public String vin;
}