package com.example.wypozyczalnia.presentation.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateClientRequest(@NotBlank String firstName, @NotBlank String lastName, @Email String email) {}
