package com.dluxe.manager.domain.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record WorkOrder(
        UUID id,
        UUID quoteId,
        UUID customerId,
        UUID vehicleId,
        List<QuoteLine> lines,
        WorkOrderStatus status,
        LocalDateTime createdAt
) {
    public WorkOrder {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(quoteId, "quoteId");
        Objects.requireNonNull(customerId, "customerId");
        Objects.requireNonNull(vehicleId, "vehicleId");
        lines = List.copyOf(lines == null ? List.of() : lines);
        status = Objects.requireNonNull(status, "status");
        createdAt = Objects.requireNonNull(createdAt, "createdAt");
    }

    public static WorkOrder fromQuote(Quote quote) {
        return new WorkOrder(
                UUID.randomUUID(),
                quote.id(),
                quote.customerId(),
                quote.vehicleId(),
                quote.lines(),
                WorkOrderStatus.RECEIVED,
                LocalDateTime.now()
        );
    }
}
