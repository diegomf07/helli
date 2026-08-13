package com.dluxe.manager.application.usecase;

import com.dluxe.manager.application.dto.RegisterVehicleRequest;
import com.dluxe.manager.application.ports.CustomerRepository;
import com.dluxe.manager.application.ports.VehicleRepository;
import com.dluxe.manager.domain.model.Vehicle;
import com.dluxe.manager.domain.valueobject.LicensePlate;
import com.dluxe.manager.domain.valueobject.Mileage;
import com.dluxe.manager.domain.valueobject.Vin;
import java.util.UUID;

public final class CreateVehicleUseCase {
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;

    public CreateVehicleUseCase(CustomerRepository customerRepository, VehicleRepository vehicleRepository) {
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public Vehicle execute(RegisterVehicleRequest request) {
        if (!customerRepository.existsById(request.customerId())) {
            throw new IllegalArgumentException("Customer not found");
        }
        var vehicle = Vehicle.create(
                UUID.randomUUID(),
                request.customerId(),
                request.make(),
                request.model(),
                request.version(),
                request.year(),
                request.color(),
                request.state(),
                new Vin(request.vin()),
                new LicensePlate(request.licensePlate()),
                new Mileage(request.mileage())
        );
        return vehicleRepository.save(vehicle);
    }
}
