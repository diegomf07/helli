package com.dluxe.manager.application.ports;

import com.dluxe.manager.domain.model.ServiceItem;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ServiceRepository {
    ServiceItem save(ServiceItem service);

    Optional<ServiceItem> findById(UUID id);

    List<ServiceItem> findAll();
}
