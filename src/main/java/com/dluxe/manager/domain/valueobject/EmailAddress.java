package com.dluxe.manager.domain.valueobject;

import java.util.Objects;

public record EmailAddress(String value) {
    public EmailAddress {
        value = requireText(value, "email");
        if (!value.contains("@") || value.startsWith("@") || value.endsWith("@")) {
            throw new DomainException("email is not valid");
        }
    }

    private static String requireText(String value, String fieldName) {
        Objects.requireNonNull(value, fieldName);
        var trimmed = value.trim();
        if (trimmed.isEmpty()) {
            throw new DomainException(fieldName + " cannot be blank");
        }
        return trimmed;
    }
}
