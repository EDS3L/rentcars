package com.example.wypozyczalnia.infrastructure.jpa.mapper;

import com.example.wypozyczalnia.domain.model.AvailabilityStatus;
import com.example.wypozyczalnia.domain.model.Car;
import com.example.wypozyczalnia.infrastructure.jpa.entity.CarEntity;

public class CarEntityMapper {
    public static Car toDomain(CarEntity e) {
        return new Car(e.getId(), e.getMake(), e.getModel(), e.getPricePerDay(),
                e.getStatus() == null ? AvailabilityStatus.AVAILABLE : e.getStatus(),
                e.getRentedByClientId());
    }
    public static CarEntity toEntity(Car c) {
        return CarEntity.builder()
                .id(c.getId())
                .make(c.getMake())
                .model(c.getModel())
                .pricePerDay(c.getPricePerDay())
                .status(c.getStatus())
                .rentedByClientId(c.getRentedByClientId().orElse(null))
                .build();
    }
}
