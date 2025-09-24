package com.example.wypozyczalnia.application.service;

import com.example.wypozyczalnia.application.command.RentCarCommand;
import com.example.wypozyczalnia.domain.model.AvailabilityStatus;
import com.example.wypozyczalnia.domain.model.Car;
import com.example.wypozyczalnia.domain.model.Client;
import com.example.wypozyczalnia.domain.port.CarRepository;
import com.example.wypozyczalnia.domain.port.ClientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RentalServiceTest {

    CarRepository carRepo = mock(CarRepository.class);
    ClientRepository clientRepo = mock(ClientRepository.class);
    RentalService service;

    @BeforeEach
    void setUp() { service = new RentalService(carRepo, clientRepo); }

    @Test
    void rentCar_rents_and_persists() {
        UUID carId = UUID.randomUUID();
        UUID clientId = UUID.randomUUID();
        Car car = new Car(carId, "Toyota", "Corolla", new BigDecimal("100"), AvailabilityStatus.AVAILABLE, null);
        when(carRepo.findById(carId)).thenReturn(Optional.of(car));
        when(clientRepo.findById(clientId)).thenReturn(Optional.of(new Client(clientId, "A","B","a@b.com")));
        when(carRepo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Car result = service.rentCar(new RentCarCommand(carId, clientId));

        assertEquals(AvailabilityStatus.RENTED, result.getStatus());
        verify(carRepo).save(any());
        ArgumentCaptor<Car> cap = ArgumentCaptor.forClass(Car.class);
        verify(carRepo).save(cap.capture());
        assertEquals(clientId, cap.getValue().getRentedByClientId().orElseThrow());
    }
}