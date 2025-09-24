package com.example.wypozyczalnia.infrastructure.jpa.adapter;

import com.example.wypozyczalnia.domain.model.Car;
import com.example.wypozyczalnia.domain.port.CarRepository;
import com.example.wypozyczalnia.infrastructure.jpa.entity.CarEntity;
import com.example.wypozyczalnia.infrastructure.jpa.mapper.CarEntityMapper;
import com.example.wypozyczalnia.infrastructure.jpa.repository.CarJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class CarRepositoryAdapter implements CarRepository {
    private final CarJpaRepository jpa;

    @Override public Car save(Car car) {
        CarEntity saved = jpa.save(CarEntityMapper.toEntity(car));
        return CarEntityMapper.toDomain(saved);
    }
    @Override public Optional<Car> findById(UUID id) {
        return jpa.findById(id).map(CarEntityMapper::toDomain);
    }
    @Override public List<Car> findAll() {
        return jpa.findAll().stream().map(CarEntityMapper::toDomain).collect(Collectors.toList());
    }
}
