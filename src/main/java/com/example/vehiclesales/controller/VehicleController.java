package com.example.vehiclesales.controller;

import com.example.vehiclesales.dto.CreateVehicleRequest;
import com.example.vehiclesales.dto.VehicleDto;
import com.example.vehiclesales.model.Vehicle;
import com.example.vehiclesales.model.VehicleStatus;
import com.example.vehiclesales.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {
    private final VehicleService svc;

    public VehicleController(VehicleService svc) { this.svc = svc; }

    @PostMapping
    public ResponseEntity<VehicleDto> create(@Valid @RequestBody CreateVehicleRequest req) {
        var v = new Vehicle(req.brand, req.model, req.year, req.color, req.price, VehicleStatus.AVAILABLE, req.vin);
        var created = svc.create(v);
        return ResponseEntity.status(201).body(toDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleDto> update(@PathVariable UUID id, @RequestBody CreateVehicleRequest req) {
        var upd = new Vehicle(req.brand, req.model, req.year, req.color, req.price, null, req.vin);
        var updated = svc.update(id, upd);
        return ResponseEntity.ok(toDto(updated));
    }

    @GetMapping
    public ResponseEntity<List<VehicleDto>> list(@RequestParam(required = false, defaultValue = "AVAILABLE") String status) {
        var s = VehicleStatus.valueOf(status.toUpperCase());
        var list = svc.listByStatus(s).stream().map(this::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleDto> get(@PathVariable UUID id) {
        var v = svc.findById(id);
        return ResponseEntity.ok(toDto(v));
    }

    private VehicleDto toDto(Vehicle v) {
        var dto = new VehicleDto();
        dto.vehicleId = v.getId();
        dto.brand = v.getBrand();
        dto.model = v.getModel();
        dto.year = v.getYear();
        dto.color = v.getColor();
        dto.price = v.getPrice();
        dto.status = v.getStatus().name();
        dto.reservedUntil = v.getReservedUntil();
        return dto;
    }
}