package com.example.wypozyczalnia.presentation.mapper;

import com.example.wypozyczalnia.domain.model.Car;
import com.example.wypozyczalnia.domain.model.Client;
import com.example.wypozyczalnia.presentation.dto.CarDto;
import com.example.wypozyczalnia.presentation.dto.ClientDto;

public class ApiMappers {
    public static CarDto toDto(Car c) {
        return new CarDto(c.getId(), c.getMake(), c.getModel(), c.getPricePerDay(), c.getStatus().name());
    }
    public static ClientDto toDto(Client cl) {
        return new ClientDto(cl.getId(), cl.getFirstName(), cl.getLastName(), cl.getEmail());
    }
}
