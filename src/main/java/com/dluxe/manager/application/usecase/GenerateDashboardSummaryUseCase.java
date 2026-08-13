package com.dluxe.manager.application.usecase;

import com.dluxe.manager.application.dto.DashboardSummary;
import com.dluxe.manager.application.ports.CustomerRepository;
import com.dluxe.manager.application.ports.QuoteRepository;
import com.dluxe.manager.application.ports.VehicleRepository;
import com.dluxe.manager.application.ports.WorkOrderRepository;
import com.dluxe.manager.domain.valueobject.Money;

public final class GenerateDashboardSummaryUseCase {
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final QuoteRepository quoteRepository;
    private final WorkOrderRepository workOrderRepository;

    public GenerateDashboardSummaryUseCase(
            CustomerRepository customerRepository,
            VehicleRepository vehicleRepository,
            QuoteRepository quoteRepository,
            WorkOrderRepository workOrderRepository
    ) {
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
        this.quoteRepository = quoteRepository;
        this.workOrderRepository = workOrderRepository;
    }

    public DashboardSummary execute() {
        var total = quoteRepository.findAll().stream()
                .map(quote -> quote.total())
                .reduce((left, right) -> left.plus(right))
                .orElse(Money.zero("MXN"));

        return new DashboardSummary(
                customerRepository.findAll().size(),
                vehicleRepository.findAll().size(),
                quoteRepository.findAll().size(),
                workOrderRepository.findAll().size(),
                total
        );
    }
}
