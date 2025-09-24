package com.example.wypozyczalnia.presentation.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record CarDto(UUID id, String make, String model, BigDecimal pricePerDay, String status) {}
