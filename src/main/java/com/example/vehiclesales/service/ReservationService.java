package com.example.vehiclesales.service;

import com.example.vehiclesales.exception.ConflictException;
import com.example.vehiclesales.model.*;
import com.example.vehiclesales.repository.ReservationRepository;
import com.example.vehiclesales.repository.SaleRepository;
import com.example.vehiclesales.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepo;
    private final VehicleRepository vehicleRepo;
    private final SaleRepository saleRepo;

    public ReservationService(ReservationRepository reservationRepo, VehicleRepository vehicleRepo, SaleRepository saleRepo) {
        this.reservationRepo = reservationRepo;
        this.vehicleRepo = vehicleRepo;
        this.saleRepo = saleRepo;
    }

    @Transactional
    public Reservation createReservation(UUID vehicleId, UUID buyerId, BigDecimal amount, int holdMinutes) {
        var vehicle = vehicleRepo.findById(vehicleId).orElseThrow(() -> new ConflictException("Vehicle not found"));
        if (vehicle.getStatus() != VehicleStatus.AVAILABLE) {
            throw new ConflictException("Vehicle not available");
        }
        // Mark as RESERVED
        vehicle.setStatus(VehicleStatus.RESERVED);
        var reservation = new Reservation();
        reservation.setVehicleId(vehicleId);
        reservation.setBuyerId(buyerId);
        reservation.setAmount(amount != null ? amount : vehicle.getPrice());
        reservation.setExpiresAt(Instant.now().plusSeconds(holdMinutes * 60L));
        // link
        var resId = reservation.getId();
        vehicle.setReservationId(resId);
        vehicle.setReservedUntil(reservation.getExpiresAt());
        vehicleRepo.save(vehicle);
        reservationRepo.save(reservation);
        return reservation;
    }

    @Transactional
    public Reservation issuePaymentCode(UUID reservationId) {
        var reservation = reservationRepo.findById(reservationId).orElseThrow(() -> new ConflictException("Reservation not found"));
        if (reservation.getStatus() != ReservationStatus.PENDING) {
            return reservation;
        }
        // Mock payment code generation (in production call PSP)
        reservation.setPaymentCode("PSP-" + UUID.randomUUID().toString().substring(0, 8));
        reservationRepo.save(reservation);
        return reservation;
    }

    @Transactional
    public void handlePaymentWebhook(String pspReference, UUID reservationId, BigDecimal amount) {
        // Idempotency: check if pspReference already processed
        if (reservationRepo.existsByPspReference(pspReference)) return;

        var reservation = reservationRepo.findById(reservationId).orElseThrow(() -> new ConflictException("Reservation not found"));
        if (reservation.getStatus() != ReservationStatus.PENDING) return;

        // update reservation and vehicle -> create sale
        reservation.setStatus(ReservationStatus.PAID);
        reservation.setPaidAt(Instant.now());
        reservation.setPspReference(pspReference);
        reservationRepo.save(reservation);

        var vehicle = vehicleRepo.findById(reservation.getVehicleId()).orElseThrow(() -> new ConflictException("Vehicle not found"));
        vehicle.setStatus(VehicleStatus.SOLD);
        vehicle.setReservedUntil(null);
        vehicle.setReservationId(null);
        vehicleRepo.save(vehicle);

        var sale = new Sale();
        sale.setVehicleId(vehicle.getId());
        sale.setBuyerId(reservation.getBuyerId());
        sale.setReservationId(reservation.getId());
        sale.setSalePrice(amount != null ? amount : reservation.getAmount());
        saleRepo.save(sale);
        // In production: trigger doc generation, email, etc.
    }

    @Transactional
    public void expireReservation(UUID reservationId) {
        var reservation = reservationRepo.findById(reservationId).orElseThrow(() -> new ConflictException("Reservation not found"));
        if (reservation.getStatus() != ReservationStatus.PENDING) return;
        reservation.setStatus(ReservationStatus.EXPIRED);
        reservationRepo.save(reservation);
        var vehicle = vehicleRepo.findById(reservation.getVehicleId()).orElseThrow(() -> new ConflictException("Vehicle not found"));
        vehicle.setStatus(VehicleStatus.AVAILABLE);
        vehicle.setReservationId(null);
        vehicle.setReservedUntil(null);
        vehicleRepo.save(vehicle);
    }
}