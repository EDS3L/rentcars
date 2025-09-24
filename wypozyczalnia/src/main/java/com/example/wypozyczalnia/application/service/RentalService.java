package com.example.wypozyczalnia.application.service;

import com.example.wypozyczalnia.application.command.RentCarCommand;
import com.example.wypozyczalnia.application.command.ReturnCarCommand;
import com.example.wypozyczalnia.domain.exception.CarNotFoundException;
import com.example.wypozyczalnia.domain.exception.ClientNotFoundException;
import com.example.wypozyczalnia.domain.model.Car;
import com.example.wypozyczalnia.domain.port.CarRepository;
import com.example.wypozyczalnia.domain.port.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class RentalService {
    private final CarRepository carRepository;
    private final ClientRepository clientRepository;

    public Car rentCar(RentCarCommand cmd) {
        Car car = carRepository.findById(cmd.carId()).orElseThrow(() -> new CarNotFoundException(cmd.carId()));
        clientRepository.findById(cmd.clientId()).orElseThrow(() -> new ClientNotFoundException(cmd.clientId()));
        car.rent(cmd.clientId());
        return carRepository.save(car);
    }

    public Car returnCar(ReturnCarCommand cmd) {
        Car car = carRepository.findById(cmd.carId()).orElseThrow(() -> new CarNotFoundException(cmd.carId()));
        car.returnCar();
        return carRepository.save(car);
    }
}