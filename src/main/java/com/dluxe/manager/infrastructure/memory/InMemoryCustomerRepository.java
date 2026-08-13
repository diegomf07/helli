package com.dluxe.manager.infrastructure.memory;

import com.dluxe.manager.application.ports.CustomerRepository;
import com.dluxe.manager.domain.model.Customer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public final class InMemoryCustomerRepository implements CustomerRepository {
    private final LinkedHashMap<UUID, Customer> store = new LinkedHashMap<>();

    @Override
    public synchronized Customer save(Customer customer) {
        store.put(customer.id(), customer);
        return customer;
    }

    @Override
    public synchronized Optional<Customer> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public synchronized List<Customer> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public synchronized boolean existsById(UUID id) {
        return store.containsKey(id);
    }

    @Override
    public synchronized void deleteById(UUID id) {
        store.remove(id);
    }
}
