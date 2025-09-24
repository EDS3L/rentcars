package com.example.wypozyczalnia.domain.exception;

import java.util.UUID;

public class CarAlreadyRentedException extends RuntimeException {
    public CarAlreadyRentedException(UUID carId) {
        super("Car " + carId + " is already rented");
    }
}