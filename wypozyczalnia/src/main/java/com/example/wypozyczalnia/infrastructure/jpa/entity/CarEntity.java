package com.example.wypozyczalnia.infrastructure.jpa.entity;

import com.example.wypozyczalnia.domain.model.AvailabilityStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "cars")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarEntity {
    @Id
    private UUID id;
    private String make;
    private String model;
    private BigDecimal pricePerDay;
    @Enumerated(EnumType.STRING)
    private AvailabilityStatus status;
    private UUID rentedByClientId;
}
