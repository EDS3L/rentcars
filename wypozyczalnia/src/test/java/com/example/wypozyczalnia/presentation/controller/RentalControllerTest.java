package com.example.wypozyczalnia.presentation.controller;

import com.example.wypozyczalnia.application.command.RentCarCommand;
import com.example.wypozyczalnia.application.service.RentalService;
import com.example.wypozyczalnia.domain.model.AvailabilityStatus;
import com.example.wypozyczalnia.domain.model.Car;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;

import java.math.BigDecimal;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RentalController.class)
class RentalControllerTest {

    @Autowired
    private ObjectMapper objectMapper;
    @Autowired private org.springframework.test.web.servlet.MockMvc mvc;

    @MockBean
    private RentalService rentalService;

    @Test
    void rent_returns_car_dto() throws Exception {
        UUID carId = UUID.randomUUID();
        UUID clientId = UUID.randomUUID();
        Car car = new Car(carId, "Skoda", "Fabia", new BigDecimal("90"), AvailabilityStatus.RENTED, clientId);
        when(rentalService.rentCar(any(RentCarCommand.class))).thenReturn(car);

        var req = """
          {"carId":"%s", "clientId":"%s"}
        """.formatted(carId, clientId);

        mvc.perform(post("/api/rentals").contentType(MediaType.APPLICATION_JSON).content(req))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(carId.toString()))
                .andExpect(jsonPath("$.status").value("RENTED"));
    }
}