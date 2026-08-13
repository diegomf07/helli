package com.dluxe.manager.application.dto;

import java.util.UUID;

public record CreateQuoteLineRequest(
        UUID serviceId
) {
}
