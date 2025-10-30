package com.example.vehiclesales.controller;

import com.example.vehiclesales.dto.CreateBuyerRequest;
import com.example.vehiclesales.model.Buyer;
import com.example.vehiclesales.service.BuyerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/buyers")
public class BuyerController {
    private final BuyerService svc;

    public BuyerController(BuyerService svc) { this.svc = svc; }

    @PostMapping
    public ResponseEntity<Buyer> create(@Valid @RequestBody CreateBuyerRequest req) {
        var b = new Buyer();
        b.setName(req.name);
        b.setEmail(req.email);
        b.setPhone(req.phone);
        b.setDocumentType(req.documentType);
        b.setDocumentNumber(req.documentNumber); // note: encrypt in production
        var created = svc.create(b);
        return ResponseEntity.status(201).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Buyer> get(@PathVariable UUID id) {
        var b = svc.findById(id);
        // Mask document number in response - naive example
        if (b.getDocumentNumber() != null && b.getDocumentNumber().length() > 4) {
            b.setDocumentNumber("****" + b.getDocumentNumber().substring(b.getDocumentNumber().length() - 4));
        }
        return ResponseEntity.ok(b);
    }
}