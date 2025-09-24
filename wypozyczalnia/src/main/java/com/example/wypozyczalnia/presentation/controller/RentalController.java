package com.example.wypozyczalnia.presentation.controller;

import com.example.wypozyczalnia.application.command.RentCarCommand;
import com.example.wypozyczalnia.application.command.ReturnCarCommand;
import com.example.wypozyczalnia.application.service.RentalService;
import com.example.wypozyczalnia.presentation.dto.CarDto;
import com.example.wypozyczalnia.presentation.dto.RentCarRequest;
import com.example.wypozyczalnia.presentation.mapper.ApiMappers;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.UUID;

@RestController
@RequestMapping("/api/rentals")
@RequiredArgsConstructor
public class RentalController {
    private final RentalService rentalService;

    @PostMapping
    public CarDto rent(@Valid @RequestBody RentCarRequest req) {
        var car = rentalService.rentCar(new RentCarCommand(req.carId(), req.clientId()));
        return ApiMappers.toDto(car);
    }

    @PostMapping("/return/{carId}")
    public CarDto returnCar(@PathVariable UUID carId) {
        var car = rentalService.returnCar(new ReturnCarCommand(carId));
        return ApiMappers.toDto(car);
    }
}
