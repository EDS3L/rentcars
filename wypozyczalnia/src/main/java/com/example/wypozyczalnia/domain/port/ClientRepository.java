package com.example.wypozyczalnia.domain.port;

import com.example.wypozyczalnia.domain.model.Client;

import java.util.*;

public interface ClientRepository {
    Client save(Client client);
    Optional<Client> findById(UUID id);
    List<Client> findAll();
}