package com.dluxe.manager.infrastructure.memory;

import com.dluxe.manager.application.ports.VehicleRepository;
import com.dluxe.manager.domain.model.Vehicle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public final class InMemoryVehicleRepository implements VehicleRepository {
    private final LinkedHashMap<UUID, Vehicle> store = new LinkedHashMap<>();

    @Override
    public synchronized Vehicle save(Vehicle vehicle) {
        store.put(vehicle.id(), vehicle);
        return vehicle;
    }

    @Override
    public synchronized Optional<Vehicle> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public synchronized List<Vehicle> findAll() {
        return new ArrayList<>(store.values());
    }
}
