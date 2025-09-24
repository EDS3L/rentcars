package com.example.wypozyczalnia.presentation.controller;

import com.example.wypozyczalnia.application.command.AddClientCommand;
import com.example.wypozyczalnia.application.service.ClientManagementService;
import com.example.wypozyczalnia.domain.model.Client;
import com.example.wypozyczalnia.presentation.dto.CreateClientRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClientController.class)
class ClientControllerTest {

    @Autowired private ObjectMapper om;
    @Autowired
    private org.springframework.test.web.servlet.MockMvc mvc;

    @MockBean
    private ClientManagementService clients;

    @Test
    void getAll_returns_list() throws Exception {
        when(clients.getAllClients()).thenReturn(List.of(new Client(UUID.randomUUID(),"A","B","a@b.com")));
        mvc.perform(get("/api/clients")).andExpect(status().isOk()).andExpect(jsonPath("$[0].email").value("a@b.com"));
    }

    @Test
    void add_returns_created_client() throws Exception {
        var created = new Client(UUID.randomUUID(),"Jan","Kowalski","j@k.com");
        when(clients.addClient(any(AddClientCommand.class))).thenReturn(created);

        var body = om.writeValueAsString(new CreateClientRequest("Jan","Kowalski","j@k.com"));
        mvc.perform(post("/api/clients").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.lastName").value("Kowalski"));
    }
}