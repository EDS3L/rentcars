package com.example.wypozyczalnia.domain.model;

import com.example.wypozyczalnia.domain.exception.CarAlreadyRentedException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    @Test
    void rent_changes_status_and_sets_client() {
        Car car = Car.createNew("Toyota","Yaris", new BigDecimal("99.99"));
        UUID clientId = UUID.randomUUID();

        car.rent(clientId);

        assertEquals(AvailabilityStatus.RENTED, car.getStatus());
        assertTrue(car.getRentedByClientId().isPresent());
        assertEquals(clientId, car.getRentedByClientId().get());
    }

    @Test
    void rent_throws_when_already_rented() {
        Car car = Car.createNew("VW","Golf", new BigDecimal("120"));
        car.rent(UUID.randomUUID());

        assertThrows(CarAlreadyRentedException.class, () -> car.rent(UUID.randomUUID()));
    }

    @Test
    void return_sets_available_and_clears_client() {
        Car car = Car.createNew("Kia","Ceed", new BigDecimal("110"));
        car.rent(UUID.randomUUID());

        car.returnCar();

        assertEquals(AvailabilityStatus.AVAILABLE, car.getStatus());
        assertTrue(car.getRentedByClientId().isEmpty());
    }
}