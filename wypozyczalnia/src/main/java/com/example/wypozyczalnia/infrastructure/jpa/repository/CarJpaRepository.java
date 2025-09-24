package com.example.wypozyczalnia.infrastructure.jpa.repository;

import com.example.wypozyczalnia.infrastructure.jpa.entity.CarEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CarJpaRepository extends JpaRepository<CarEntity, UUID> {}
