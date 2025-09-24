package com.example.wypozyczalnia.domain.model;

import java.util.UUID;

public class Client {
    private final UUID id;
    private final String firstName;
    private final String lastName;
    private final String email;

    public Client(UUID id, String firstName, String lastName, String email) {
        if (id == null) throw new IllegalArgumentException("id cannot be null");
        if (firstName == null || firstName.isBlank()) throw new IllegalArgumentException("firstName cannot be blank");
        if (lastName == null || lastName.isBlank()) throw new IllegalArgumentException("lastName cannot be blank");
        if (email == null || email.isBlank()) throw new IllegalArgumentException("email cannot be blank");
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public static Client createNew(String firstName, String lastName, String email) {
        return new Client(UUID.randomUUID(), firstName, lastName, email);
    }

    public UUID getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
}