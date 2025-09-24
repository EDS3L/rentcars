package com.example.wypozyczalnia.application.service;


import com.example.wypozyczalnia.application.command.AddClientCommand;
import com.example.wypozyczalnia.domain.model.Client;
import com.example.wypozyczalnia.domain.port.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientManagementService {
    private final ClientRepository clientRepository;

    public Client addClient(AddClientCommand cmd) {
        Client c = Client.createNew(cmd.firstName(), cmd.lastName(), cmd.email());
        return clientRepository.save(c);
    }

    @Transactional(readOnly = true)
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }
}