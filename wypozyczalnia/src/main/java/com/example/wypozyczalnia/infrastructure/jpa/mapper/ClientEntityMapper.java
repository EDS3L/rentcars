package com.example.wypozyczalnia.infrastructure.jpa.mapper;


import com.example.wypozyczalnia.domain.model.Client;
import com.example.wypozyczalnia.infrastructure.jpa.entity.ClientEntity;

public class ClientEntityMapper {
    public static Client toDomain(ClientEntity e) {
        return new Client(e.getId(), e.getFirstName(), e.getLastName(), e.getEmail());
    }
    public static ClientEntity toEntity(Client c) {
        return ClientEntity.builder()
                .id(c.getId())
                .firstName(c.getFirstName())
                .lastName(c.getLastName())
                .email(c.getEmail())
                .build();
    }
}
