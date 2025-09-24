package com.example.wypozyczalnia.application.service;

import com.example.wypozyczalnia.application.command.AddCarCommand;
import com.example.wypozyczalnia.domain.model.Car;
import com.example.wypozyczalnia.domain.port.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FleetManagementService {
    private final CarRepository carRepository;

    public Car addCar(AddCarCommand cmd) {
        Car car = Car.createNew(cmd.make(), cmd.model(), cmd.pricePerDay());
        return carRepository.save(car);
    }

    @Transactional(readOnly = true)
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }
}