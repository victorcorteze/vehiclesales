package com.example.vehiclesales.repository;

import com.example.vehiclesales.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReservationRepository extends JpaRepository<Reservation, UUID> {
    boolean existsByPspReference(String pspReference);
}