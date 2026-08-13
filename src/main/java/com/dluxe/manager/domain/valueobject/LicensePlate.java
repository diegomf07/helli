package com.dluxe.manager.domain.valueobject;

import java.util.Locale;

public record LicensePlate(String value) {
    public LicensePlate {
        value = requireText(value, "licensePlate").toUpperCase(Locale.ROOT);
        if (!value.matches("[A-Z0-9-]{3,10}")) {
            throw new DomainException("license plate is not valid");
        }
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new DomainException(fieldName + " cannot be blank");
        }
        return value.trim();
    }
}
