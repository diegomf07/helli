package com.dluxe.manager.domain.model;

import com.dluxe.manager.domain.valueobject.Money;
import java.util.Objects;
import java.util.UUID;

public record QuoteLine(
        UUID serviceId,
        String serviceName,
        Money unitPrice,
        int quantity
) {
    public QuoteLine {
        Objects.requireNonNull(serviceId, "serviceId");
        serviceName = requireText(serviceName, "serviceName");
        unitPrice = Objects.requireNonNull(unitPrice, "unitPrice");
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be greater than zero");
        }
    }

    public Money subtotal() {
        return unitPrice.multiply(quantity);
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
        return value.trim();
    }
}
