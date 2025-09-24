package com.example.wypozyczalnia.presentation.controller;


import com.example.wypozyczalnia.application.command.AddClientCommand;
import com.example.wypozyczalnia.application.service.ClientManagementService;
import com.example.wypozyczalnia.presentation.dto.ClientDto;
import com.example.wypozyczalnia.presentation.dto.CreateClientRequest;
import com.example.wypozyczalnia.presentation.mapper.ApiMappers;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientManagementService clientService;

    @GetMapping
    public List<ClientDto> getAll() {
        return clientService.getAllClients().stream().map(ApiMappers::toDto).toList();
    }

    @PostMapping
    public ResponseEntity<ClientDto> add(@Valid @RequestBody CreateClientRequest req) {
        var created = clientService.addClient(new AddClientCommand(req.firstName(), req.lastName(), req.email()));
        return ResponseEntity.created(URI.create("/api/clients/" + created.getId()))
                .body(ApiMappers.toDto(created));
    }
}
