package com.dluxe.manager.infrastructure.memory;

import com.dluxe.manager.application.ports.WorkOrderRepository;
import com.dluxe.manager.domain.model.WorkOrder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public final class InMemoryWorkOrderRepository implements WorkOrderRepository {
    private final LinkedHashMap<UUID, WorkOrder> store = new LinkedHashMap<>();

    @Override
    public synchronized WorkOrder save(WorkOrder workOrder) {
        store.put(workOrder.id(), workOrder);
        return workOrder;
    }

    @Override
    public synchronized Optional<WorkOrder> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public synchronized List<WorkOrder> findAll() {
        return new ArrayList<>(store.values());
    }
}
