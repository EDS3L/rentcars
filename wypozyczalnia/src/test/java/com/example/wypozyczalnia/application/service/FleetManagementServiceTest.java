package com.example.wypozyczalnia.application.service;



import com.example.wypozyczalnia.application.command.AddCarCommand;
import com.example.wypozyczalnia.domain.model.AvailabilityStatus;
import com.example.wypozyczalnia.domain.model.Car;
import com.example.wypozyczalnia.domain.port.CarRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FleetManagementServiceTest {

    private CarRepository carRepo;
    private FleetManagementService service;

    @BeforeEach
    void setUp() {
        carRepo = mock(CarRepository.class);
        service = new FleetManagementService(carRepo);
    }

    @Test
    void addCar_saves_and_returns_domain_object() {
        when(carRepo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Car c = service.addCar(new AddCarCommand("Toyota","Corolla", new BigDecimal("100")));

        assertEquals("Toyota", c.getMake());
        assertEquals(AvailabilityStatus.AVAILABLE, c.getStatus());
        verify(carRepo).save(any(Car.class));
    }

    @Test
    void getAllCars_returns_list_from_repo() {
        var c = new Car(UUID.randomUUID(),"Skoda","Fabia", new BigDecimal("90"), AvailabilityStatus.AVAILABLE, null);
        when(carRepo.findAll()).thenReturn(List.of(c));

        var all = service.getAllCars();
        assertEquals(1, all.size());
        assertEquals("Fabia", all.get(0).getModel());
    }
}