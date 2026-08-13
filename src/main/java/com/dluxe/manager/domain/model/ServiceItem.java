package com.dluxe.manager.domain.model;

import com.dluxe.manager.domain.valueobject.Money;
import java.util.Objects;
import java.util.UUID;

public record ServiceItem(
        UUID id,
        String name,
        String description,
        Money basePrice,
        int estimatedMinutes
) {
    public ServiceItem {
        Objects.requireNonNull(id, "id");
        name = requireText(name, "name");
        description = description == null ? "" : description.trim();
        basePrice = Objects.requireNonNull(basePrice, "basePrice");
        if (estimatedMinutes <= 0) {
            throw new IllegalArgumentException("estimatedMinutes must be greater than zero");
        }
    }

    public static ServiceItem create(UUID id, String name, String description, Money basePrice, int estimatedMinutes) {
        return new ServiceItem(id, name, description, basePrice, estimatedMinutes);
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
        return value.trim();
    }
}
