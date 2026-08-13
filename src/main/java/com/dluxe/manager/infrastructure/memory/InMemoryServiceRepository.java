package com.dluxe.manager.infrastructure.memory;

import com.dluxe.manager.application.ports.ServiceRepository;
import com.dluxe.manager.domain.model.ServiceItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public final class InMemoryServiceRepository implements ServiceRepository {
    private final LinkedHashMap<UUID, ServiceItem> store = new LinkedHashMap<>();

    @Override
    public synchronized ServiceItem save(ServiceItem service) {
        store.put(service.id(), service);
        return service;
    }

    @Override
    public synchronized Optional<ServiceItem> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public synchronized List<ServiceItem> findAll() {
        return new ArrayList<>(store.values());
    }
}
