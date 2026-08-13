package com.dluxe.manager.domain.valueobject;

public record PhoneNumber(String value) {
    public PhoneNumber {
        value = requireText(value, "phone").replaceAll("\\s+", "");
        if (!value.matches("[+0-9]{7,16}")) {
            throw new DomainException("phone is not valid");
        }
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new DomainException(fieldName + " cannot be blank");
        }
        return value.trim();
    }
}
