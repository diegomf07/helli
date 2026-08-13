package com.dluxe.manager.application.dto;

import com.dluxe.manager.domain.valueobject.Money;

public record DashboardSummary(
        long customers,
        long vehicles,
        long quotes,
        long workOrders,
        Money quotedRevenue
) {
}
