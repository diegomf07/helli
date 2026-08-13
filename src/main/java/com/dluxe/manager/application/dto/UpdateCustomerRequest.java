package com.dluxe.manager.application.dto;

import java.util.Set;
import java.util.UUID;

public record UpdateCustomerRequest(
        UUID id,
        String name,
        String phone,
        String email,
        Set<String> labels
) {
}
