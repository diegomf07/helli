package com.dluxe.manager.application.usecase;

import com.dluxe.manager.application.dto.UpdateCustomerRequest;
import com.dluxe.manager.application.ports.CustomerRepository;
import com.dluxe.manager.domain.model.Customer;
import com.dluxe.manager.domain.valueobject.EmailAddress;
import com.dluxe.manager.domain.valueobject.PhoneNumber;

public final class UpdateCustomerUseCase {
    private final CustomerRepository customerRepository;

    public UpdateCustomerUseCase(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer execute(UpdateCustomerRequest request) {
        var current = customerRepository.findById(request.id())
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));

        var updated = current.withProfile(
                request.name(),
                new PhoneNumber(request.phone()),
                new EmailAddress(request.email()),
                request.labels()
        );
        return customerRepository.save(updated);
    }
}
