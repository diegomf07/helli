package com.dluxe.manager.application.ports;

import com.dluxe.manager.domain.model.Customer;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository {
    Customer save(Customer customer);

    Optional<Customer> findById(UUID id);

    List<Customer> findAll();

    boolean existsById(UUID id);

    void deleteById(UUID id);
}
