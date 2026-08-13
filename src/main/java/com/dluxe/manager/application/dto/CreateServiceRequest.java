package com.dluxe.manager.application.dto;

import java.math.BigDecimal;

public record CreateServiceRequest(
        String name,
        String description,
        BigDecimal basePrice,
        int estimatedMinutes
) {
}
