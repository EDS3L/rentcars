package com.example.wypozyczalnia.application.command;

import java.util.UUID;

public record RentCarCommand(UUID carId, UUID clientId) {}
