package com.example.vehiclesales.service;

import com.example.vehiclesales.model.Vehicle;
import com.example.vehiclesales.model.VehicleStatus;
import com.example.vehiclesales.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class VehicleService {
    private final VehicleRepository repo;

    public VehicleService(VehicleRepository repo) {
        this.repo = repo;
    }

    public Vehicle create(Vehicle v) {
        return repo.save(v);
    }

    public Vehicle update(UUID id, Vehicle update) {
        var opt = repo.findById(id);
        if (opt.isEmpty()) throw new RuntimeException("Vehicle not found");
        var v = opt.get();
        v.setBrand(update.getBrand() != null ? update.getBrand() : v.getBrand());
        v.setModel(update.getModel() != null ? update.getModel() : v.getModel());
        v.setColor(update.getColor() != null ? update.getColor() : v.getColor());
        v.setPrice(update.getPrice() != null ? update.getPrice() : v.getPrice());
        v.setYear(update.getYear() != null ? update.getYear() : v.getYear());
        v.setVin(update.getVin() != null ? update.getVin() : v.getVin());
        v.setUpdatedAt(java.time.Instant.now());
        return repo.save(v);
    }

    public Vehicle findById(UUID id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Vehicle not found"));
    }

    public List<Vehicle> listByStatus(VehicleStatus status) {
        return repo.findByStatusOrderByPriceAsc(status);
    }
}