package com.dluxe.manager.application.usecase;

import com.dluxe.manager.application.ports.CustomerRepository;
import java.util.UUID;

public final class DeleteCustomerUseCase {
    private final CustomerRepository customerRepository;

    public DeleteCustomerUseCase(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void execute(UUID customerId) {
        customerRepository.deleteById(customerId);
    }
}
