package com.dluxe.manager.application.usecase;

import com.dluxe.manager.application.dto.CreateServiceRequest;
import com.dluxe.manager.application.ports.ServiceRepository;
import com.dluxe.manager.domain.model.ServiceItem;
import com.dluxe.manager.domain.valueobject.Money;
import java.util.UUID;

public final class CreateServiceUseCase {
    private final ServiceRepository serviceRepository;

    public CreateServiceUseCase(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public ServiceItem execute(CreateServiceRequest request) {
        var service = ServiceItem.create(
                UUID.randomUUID(),
                request.name(),
                request.description(),
                Money.of("MXN", request.basePrice()),
                request.estimatedMinutes()
        );
        return serviceRepository.save(service);
    }
}
