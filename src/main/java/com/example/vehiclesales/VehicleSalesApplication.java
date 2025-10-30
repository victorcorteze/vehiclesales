package com.example.vehiclesales;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example.vehiclesales", "br.com.fiap.soat.vehiclesales"})
public class VehicleSalesApplication {
    public static void main(String[] args) {
        SpringApplication.run(VehicleSalesApplication.class, args);
    }
}