package com.example.vehiclesales.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CreateBuyerRequest {
    @NotBlank
    public String name;
    @Email
    public String email;
    public String phone;
    public String documentType;
    public String documentNumber;
}