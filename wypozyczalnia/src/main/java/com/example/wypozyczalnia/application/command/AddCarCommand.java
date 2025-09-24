package com.example.wypozyczalnia.application.command;

import java.math.BigDecimal;

public record AddCarCommand(String make, String model, BigDecimal pricePerDay) {}