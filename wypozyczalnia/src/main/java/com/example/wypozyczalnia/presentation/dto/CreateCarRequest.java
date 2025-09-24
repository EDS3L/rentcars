package com.example.wypozyczalnia.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CreateCarRequest(@NotBlank String make, @NotBlank String model, @Positive BigDecimal pricePerDay) {}
