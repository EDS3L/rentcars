package com.example.wypozyczalnia.application.service;


import com.example.wypozyczalnia.application.command.AddClientCommand;
import com.example.wypozyczalnia.domain.model.Client;
import com.example.wypozyczalnia.domain.port.ClientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClientManagementServiceTest {

    private ClientRepository repo;
    private ClientManagementService service;

    @BeforeEach
    void setUp() {
        repo = mock(ClientRepository.class);
        service = new ClientManagementService(repo);
    }

    @Test
    void addClient_saves_and_returns() {
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Client c = service.addClient(new AddClientCommand("Anna","Nowak","a@b.com"));

        assertEquals("Anna", c.getFirstName());
        verify(repo).save(any(Client.class));
    }

    @Test
    void getAllClients_returns_list() {
        when(repo.findAll()).thenReturn(List.of(new Client(UUID.randomUUID(),"J","K","j@k.com")));
        assertEquals(1, service.getAllClients().size());
    }
}