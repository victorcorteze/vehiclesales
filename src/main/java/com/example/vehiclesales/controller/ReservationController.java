package com.example.vehiclesales.controller;

import com.example.vehiclesales.dto.CreateReservationRequest;
import com.example.vehiclesales.model.Reservation;
import com.example.vehiclesales.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
    private final ReservationService svc;

    public ReservationController(ReservationService svc) { this.svc = svc; }

    @PostMapping
    public ResponseEntity<Reservation> create(@Valid @RequestBody CreateReservationRequest req, @RequestHeader(value = "Idempotency-Key", required = false) String idempotencyKey) {
        // Idempotency-Key handling could be implemented (store in table). For brevity, not implemented here.
        var reservation = svc.createReservation(req.vehicleId, req.buyerId, req.amount, req.holdMinutes);
        return ResponseEntity.status(201).body(reservation);
    }

    @PostMapping("/{id}/issue-payment")
    public ResponseEntity<Reservation> issuePayment(@PathVariable UUID id) {
        var reservation = svc.issuePaymentCode(id);
        return ResponseEntity.ok(reservation);
    }
}