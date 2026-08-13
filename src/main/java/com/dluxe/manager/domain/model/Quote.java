package com.dluxe.manager.domain.model;

import com.dluxe.manager.domain.valueobject.Money;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record Quote(
        UUID id,
        UUID customerId,
        UUID vehicleId,
        List<QuoteLine> lines,
        String notes,
        QuoteStatus status,
        LocalDateTime createdAt
) {
    public Quote {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(customerId, "customerId");
        Objects.requireNonNull(vehicleId, "vehicleId");
        lines = List.copyOf(lines == null ? List.of() : lines);
        notes = notes == null ? "" : notes.trim();
        status = Objects.requireNonNull(status, "status");
        createdAt = Objects.requireNonNull(createdAt, "createdAt");
    }

    public static Quote create(
            UUID id,
            UUID customerId,
            UUID vehicleId,
            List<QuoteLine> lines,
            String notes,
            LocalDateTime createdAt
    ) {
        return new Quote(id, customerId, vehicleId, lines, notes, QuoteStatus.DRAFT, createdAt);
    }

    public Money total() {
        return lines.stream()
                .map(QuoteLine::subtotal)
                .reduce(Money.zero("MXN"), Money::plus);
    }

    public Quote withStatus(QuoteStatus status) {
        return new Quote(id, customerId, vehicleId, lines, notes, status, createdAt);
    }
}
