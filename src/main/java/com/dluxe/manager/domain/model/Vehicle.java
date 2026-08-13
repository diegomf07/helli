package com.dluxe.manager.domain.model;

import com.dluxe.manager.domain.valueobject.LicensePlate;
import com.dluxe.manager.domain.valueobject.Mileage;
import com.dluxe.manager.domain.valueobject.Vin;
import java.util.Objects;
import java.util.UUID;

public record Vehicle(
        UUID id,
        UUID customerId,
        String make,
        String model,
        String version,
        int year,
        String color,
        String state,
        Vin vin,
        LicensePlate licensePlate,
        Mileage mileage
) {
    public Vehicle {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(customerId, "customerId");
        make = requireText(make, "make");
        model = requireText(model, "model");
        version = requireText(version, "version");
        color = requireText(color, "color");
        state = requireText(state, "state");
        vin = Objects.requireNonNull(vin, "vin");
        licensePlate = Objects.requireNonNull(licensePlate, "licensePlate");
        mileage = Objects.requireNonNull(mileage, "mileage");
        if (year < 1950) {
            throw new IllegalArgumentException("year is not valid");
        }
    }

    public static Vehicle create(
            UUID id,
            UUID customerId,
            String make,
            String model,
            String version,
            int year,
            String color,
            String state,
            Vin vin,
            LicensePlate licensePlate,
            Mileage mileage
    ) {
        return new Vehicle(id, customerId, make, model, version, year, color, state, vin, licensePlate, mileage);
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
        return value.trim();
    }
}
