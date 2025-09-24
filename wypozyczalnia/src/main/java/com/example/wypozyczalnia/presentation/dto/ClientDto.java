package com.example.wypozyczalnia.presentation.dto;

import java.util.UUID;

public record ClientDto(UUID id, String firstName, String lastName, String email) {}