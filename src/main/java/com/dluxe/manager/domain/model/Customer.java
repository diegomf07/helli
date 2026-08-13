package com.dluxe.manager.domain.model;

import com.dluxe.manager.domain.valueobject.EmailAddress;
import com.dluxe.manager.domain.valueobject.PhoneNumber;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public record Customer(
        UUID id,
        String name,
        PhoneNumber phoneNumber,
        EmailAddress emailAddress,
        Set<String> labels,
        LocalDateTime createdAt
) {
    public Customer {
        Objects.requireNonNull(id, "id");
        name = requireText(name, "name");
        phoneNumber = Objects.requireNonNull(phoneNumber, "phoneNumber");
        emailAddress = Objects.requireNonNull(emailAddress, "emailAddress");
        createdAt = Objects.requireNonNull(createdAt, "createdAt");
        labels = labels == null ? Set.of() : Collections.unmodifiableSet(new LinkedHashSet<>(labels));
    }

    public static Customer create(
            UUID id,
            String name,
            PhoneNumber phoneNumber,
            EmailAddress emailAddress,
            Set<String> labels,
            LocalDateTime createdAt
    ) {
        return new Customer(id, name, phoneNumber, emailAddress, labels, createdAt);
    }

    public Customer withProfile(String name, PhoneNumber phoneNumber, EmailAddress emailAddress, Set<String> labels) {
        return new Customer(id, name, phoneNumber, emailAddress, labels, createdAt);
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
        return value.trim();
    }
}
