package com.dluxe.manager.domain.valueobject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record Money(String currency, BigDecimal amount) implements Comparable<Money> {
    public Money {
        currency = requireText(currency, "currency").toUpperCase();
        amount = Objects.requireNonNull(amount, "amount").setScale(2, RoundingMode.HALF_UP);
        if (amount.signum() < 0) {
            throw new DomainException("amount cannot be negative");
        }
    }

    public static Money zero(String currency) {
        return new Money(currency, BigDecimal.ZERO);
    }

    public static Money of(String currency, BigDecimal amount) {
        return new Money(currency, amount);
    }

    public Money plus(Money other) {
        requireSameCurrency(other);
        return new Money(currency, amount.add(other.amount));
    }

    public Money minus(Money other) {
        requireSameCurrency(other);
        var result = amount.subtract(other.amount);
        if (result.signum() < 0) {
            throw new DomainException("result cannot be negative");
        }
        return new Money(currency, result);
    }

    public Money multiply(int quantity) {
        if (quantity <= 0) {
            throw new DomainException("quantity must be greater than zero");
        }
        return new Money(currency, amount.multiply(BigDecimal.valueOf(quantity)));
    }

    @Override
    public int compareTo(Money other) {
        requireSameCurrency(other);
        return amount.compareTo(other.amount);
    }

    @Override
    public String toString() {
        return currency + " " + amount.toPlainString();
    }

    private void requireSameCurrency(Money other) {
        Objects.requireNonNull(other, "other");
        if (!currency.equals(other.currency)) {
            throw new DomainException("currency mismatch");
        }
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new DomainException(fieldName + " cannot be blank");
        }
        return value.trim();
    }
}
