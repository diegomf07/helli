package com.dluxe.manager.domain.valueobject;

public record Mileage(long value) {
    public Mileage {
        if (value < 0) {
            throw new DomainException("mileage cannot be negative");
        }
    }
}
