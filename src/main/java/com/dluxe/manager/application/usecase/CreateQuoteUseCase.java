package com.dluxe.manager.application.usecase;

import com.dluxe.manager.application.dto.CreateQuoteLineRequest;
import com.dluxe.manager.application.dto.CreateQuoteRequest;
import com.dluxe.manager.application.ports.CustomerRepository;
import com.dluxe.manager.application.ports.QuoteRepository;
import com.dluxe.manager.application.ports.ServiceRepository;
import com.dluxe.manager.application.ports.VehicleRepository;
import com.dluxe.manager.domain.model.Quote;
import com.dluxe.manager.domain.model.QuoteLine;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public final class CreateQuoteUseCase {
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final ServiceRepository serviceRepository;
    private final QuoteRepository quoteRepository;

    public CreateQuoteUseCase(
            CustomerRepository customerRepository,
            VehicleRepository vehicleRepository,
            ServiceRepository serviceRepository,
            QuoteRepository quoteRepository
    ) {
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
        this.serviceRepository = serviceRepository;
        this.quoteRepository = quoteRepository;
    }

    public Quote execute(CreateQuoteRequest request) {
        if (!customerRepository.existsById(request.customerId())) {
            throw new IllegalArgumentException("Customer not found");
        }
        if (vehicleRepository.findById(request.vehicleId()).isEmpty()) {
            throw new IllegalArgumentException("Vehicle not found");
        }

        List<QuoteLine> lines = request.lines().stream()
                .map(this::toLine)
                .toList();

        var quote = Quote.create(
                UUID.randomUUID(),
                request.customerId(),
                request.vehicleId(),
                lines,
                request.notes(),
                LocalDateTime.now()
        );
        return quoteRepository.save(quote);
    }

    private QuoteLine toLine(CreateQuoteLineRequest request) {
        var service = serviceRepository.findById(request.serviceId())
                .orElseThrow(() -> new IllegalArgumentException("Service not found"));
        return new QuoteLine(
                service.id(),
                service.name(),
                service.basePrice(),
                1
        );
    }
}
