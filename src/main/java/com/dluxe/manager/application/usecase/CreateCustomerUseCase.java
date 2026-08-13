package com.dluxe.manager.application.usecase;

import com.dluxe.manager.application.dto.CreateCustomerRequest;
import com.dluxe.manager.application.ports.CustomerRepository;
import com.dluxe.manager.domain.model.Customer;
import com.dluxe.manager.domain.valueobject.EmailAddress;
import com.dluxe.manager.domain.valueobject.PhoneNumber;
import java.time.LocalDateTime;
import java.util.UUID;

public final class CreateCustomerUseCase {
    private final CustomerRepository customerRepository;

    public CreateCustomerUseCase(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer execute(CreateCustomerRequest request) {
        var customer = Customer.create(
                UUID.randomUUID(),
                request.name(),
                new PhoneNumber(request.phone()),
                new EmailAddress(request.email()),
                request.labels(),
                LocalDateTime.now()
        );
        return customerRepository.save(customer);
    }
}
