package com.example.wypozyczalnia.infrastructure.jpa.adapter;

import com.example.wypozyczalnia.domain.model.Client;
import com.example.wypozyczalnia.domain.port.ClientRepository;
import com.example.wypozyczalnia.infrastructure.jpa.mapper.ClientEntityMapper;
import com.example.wypozyczalnia.infrastructure.jpa.repository.ClientJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class ClientRepositoryAdapter implements ClientRepository {
    private final ClientJpaRepository jpa;

    @Override public Client save(Client client) {
        return ClientEntityMapper.toDomain(jpa.save(ClientEntityMapper.toEntity(client)));
    }
    @Override public Optional<Client> findById(UUID id) {
        return jpa.findById(id).map(ClientEntityMapper::toDomain);
    }
    @Override public List<Client> findAll() {
        return jpa.findAll().stream().map(ClientEntityMapper::toDomain).collect(Collectors.toList());
    }
}