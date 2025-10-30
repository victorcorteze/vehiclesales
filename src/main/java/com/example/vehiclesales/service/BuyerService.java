package com.example.vehiclesales.service;

import com.example.vehiclesales.model.Buyer;
import com.example.vehiclesales.repository.BuyerRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BuyerService {
    private final BuyerRepository repo;

    public BuyerService(BuyerRepository repo) {
        this.repo = repo;
    }

    public Buyer create(Buyer b) {
        return repo.save(b);
    }

    public Buyer findById(UUID id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Buyer not found"));
    }
}