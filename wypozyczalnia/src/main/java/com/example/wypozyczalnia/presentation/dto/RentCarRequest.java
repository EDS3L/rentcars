package com.example.wypozyczalnia.presentation.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record RentCarRequest(@NotNull UUID carId, @NotNull UUID clientId) {}
