package com.dluxe.manager.domain.valueobject;

import java.util.Locale;

public record Vin(String value) {
    public Vin {
        value = requireText(value, "vin").toUpperCase(Locale.ROOT);
        if (!value.matches("[A-HJ-NPR-Z0-9]{17}")) {
            throw new DomainException("vin is not valid");
        }
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new DomainException(fieldName + " cannot be blank");
        }
        return value.trim();
    }
}
