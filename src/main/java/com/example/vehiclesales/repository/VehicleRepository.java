package com.example.vehiclesales.repository;

import com.example.vehiclesales.model.Vehicle;
import com.example.vehiclesales.model.VehicleStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {
    List<Vehicle> findByStatusOrderByPriceAsc(VehicleStatus status);
}