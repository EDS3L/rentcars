package com.example.wypozyczalnia.presentation.controller;

import com.example.wypozyczalnia.application.command.AddCarCommand;
import com.example.wypozyczalnia.application.service.FleetManagementService;
import com.example.wypozyczalnia.domain.model.AvailabilityStatus;
import com.example.wypozyczalnia.domain.model.Car;
import com.example.wypozyczalnia.presentation.dto.CreateCarRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CarController.class)
class CarControllerTest {

    @Autowired
    private ObjectMapper om;
    @Autowired
    private org.springframework.test.web.servlet.MockMvc mvc;

    @MockBean
    private FleetManagementService fleet;

    @Test
    void getAll_returns_list() throws Exception {
        var car = new Car(UUID.randomUUID(), "Toyota", "Yaris", new BigDecimal("99.99"), AvailabilityStatus.AVAILABLE, null);
        when(fleet.getAllCars()).thenReturn(List.of(car));

        mvc.perform(get("/api/cars"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].make").value("Toyota"));
    }

    @Test
    void add_returns_created_car() throws Exception {
        var created = new Car(UUID.randomUUID(), "Kia", "Ceed", new BigDecimal("100"), AvailabilityStatus.AVAILABLE, null);
        when(fleet.addCar(any(AddCarCommand.class))).thenReturn(created);

        var body = om.writeValueAsString(new CreateCarRequest("Kia", "Ceed", new BigDecimal("100")));
        mvc.perform(post("/api/cars").contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.make").value("Kia"));
    }
}