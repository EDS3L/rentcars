package com.example.wypozyczalnia.infrastructure.jpa.repository;

import com.example.wypozyczalnia.infrastructure.jpa.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClientJpaRepository extends JpaRepository<ClientEntity, UUID> {}
