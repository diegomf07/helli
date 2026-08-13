package com.dluxe.manager.application.dto;

import java.util.List;
import java.util.UUID;

public record CreateQuoteRequest(
        UUID customerId,
        UUID vehicleId,
        List<CreateQuoteLineRequest> lines,
        String notes
) {
}
