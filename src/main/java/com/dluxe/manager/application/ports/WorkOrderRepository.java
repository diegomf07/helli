package com.dluxe.manager.application.ports;

import com.dluxe.manager.domain.model.WorkOrder;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WorkOrderRepository {
    WorkOrder save(WorkOrder workOrder);

    Optional<WorkOrder> findById(UUID id);

    List<WorkOrder> findAll();
}
