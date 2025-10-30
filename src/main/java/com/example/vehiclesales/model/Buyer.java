package com.example.vehiclesales.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "buyers")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Buyer {
    @Id
    private UUID id;

    private String name;
    @Column(unique = true)
    private String email;
    private String phone;
    private String documentType;
    private String documentNumber; // In production: store encrypted or tokenized
    private Instant createdAt;
    private Instant updatedAt;

}