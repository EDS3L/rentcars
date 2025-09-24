package com.example.wypozyczalnia.presentation.advice;

import com.example.wypozyczalnia.application.command.RentCarCommand;
import com.example.wypozyczalnia.application.service.RentalService;
import com.example.wypozyczalnia.domain.exception.CarAlreadyRentedException;
import com.example.wypozyczalnia.presentation.controller.RentalController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = RentalController.class)
class GlobalExceptionHandlerTest {

    @Autowired
    private org.springframework.test.web.servlet.MockMvc mvc;
    @MockBean
    private RentalService rental;

    @Test
    void carAlreadyRented_returns_409() throws Exception {
        when(rental.rentCar(any(RentCarCommand.class))).thenThrow(new CarAlreadyRentedException(UUID.randomUUID()));
        String body = """
          {"carId":"%s","clientId":"%s"}
        """.formatted(UUID.randomUUID(), UUID.randomUUID());

        mvc.perform(post("/api/rentals").contentType("application/json").content(body))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("CAR_ALREADY_RENTED"));
    }
}