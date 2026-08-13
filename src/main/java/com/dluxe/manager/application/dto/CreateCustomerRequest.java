package com.dluxe.manager.application.dto;

import java.util.Set;

public record CreateCustomerRequest(
        String name,
        String phone,
        String email,
        Set<String> labels
) {
}
