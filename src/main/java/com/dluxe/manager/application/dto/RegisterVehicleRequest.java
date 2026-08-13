package com.dluxe.manager.application.dto;

import java.util.UUID;

public record RegisterVehicleRequest(
        UUID customerId,
        String make,
        String model,
        String version,
        int year,
        String color,
        String state,
        String vin,
        String licensePlate,
        long mileage
) {
}
