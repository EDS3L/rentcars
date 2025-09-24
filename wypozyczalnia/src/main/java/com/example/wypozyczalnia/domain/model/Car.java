package com.example.wypozyczalnia.domain.model;


import com.example.wypozyczalnia.domain.exception.CarAlreadyRentedException;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class Car {
    private final UUID id;
    private final String make;
    private final String model;
    private final BigDecimal pricePerDay;
    private AvailabilityStatus status;
    private UUID rentedByClientId;

    public Car(UUID id, String make, String model, BigDecimal pricePerDay,
               AvailabilityStatus status, UUID rentedByClientId) {
        if (id == null) throw new IllegalArgumentException("id cannot be null");
        if (make == null || make.isBlank()) throw new IllegalArgumentException("make cannot be blank");
        if (model == null || model.isBlank()) throw new IllegalArgumentException("model cannot be blank");
        if (pricePerDay == null || pricePerDay.signum() <= 0) throw new IllegalArgumentException("pricePerDay must be > 0");
        this.id = id;
        this.make = make;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.status = status == null ? AvailabilityStatus.AVAILABLE : status;
        this.rentedByClientId = rentedByClientId;
    }

    public static Car createNew(String make, String model, BigDecimal pricePerDay) {
        return new Car(UUID.randomUUID(), make, model, pricePerDay, AvailabilityStatus.AVAILABLE, null);
    }

    public void rent(UUID clientId) {
        if (status == AvailabilityStatus.RENTED) throw new CarAlreadyRentedException(id);
        this.status = AvailabilityStatus.RENTED;
        this.rentedByClientId = Objects.requireNonNull(clientId);
    }

    public void returnCar() {
        this.status = AvailabilityStatus.AVAILABLE;
        this.rentedByClientId = null;
    }


    public UUID getId() { return id; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public BigDecimal getPricePerDay() { return pricePerDay; }
    public AvailabilityStatus getStatus() { return status; }
    public Optional<UUID> getRentedByClientId() { return Optional.ofNullable(rentedByClientId); }
}