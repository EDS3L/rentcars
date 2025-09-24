package com.example.wypozyczalnia.presentation.controller;

import com.example.wypozyczalnia.application.command.AddCarCommand;
import com.example.wypozyczalnia.application.service.FleetManagementService;
import com.example.wypozyczalnia.presentation.dto.CarDto;
import com.example.wypozyczalnia.presentation.dto.CreateCarRequest;
import com.example.wypozyczalnia.presentation.mapper.ApiMappers;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {
    private final FleetManagementService fleetService;

    @GetMapping
    public List<CarDto> getAll() {
        return fleetService.getAllCars().stream().map(ApiMappers::toDto).toList();
    }

    @PostMapping
    public ResponseEntity<CarDto> add(@Valid @RequestBody CreateCarRequest req) {
        var created = fleetService.addCar(new AddCarCommand(req.make(), req.model(), req.pricePerDay()));
        return ResponseEntity.created(URI.create("/api/cars/" + created.getId()))
                .body(ApiMappers.toDto(created));
    }
}
