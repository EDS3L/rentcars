package com.example.wypozyczalnia.domain.port;

import com.example.wypozyczalnia.domain.model.Car;

import java.util.*;

public interface CarRepository {
    Car save(Car car);
    Optional<Car> findById(UUID id);
    List<Car> findAll();
}
