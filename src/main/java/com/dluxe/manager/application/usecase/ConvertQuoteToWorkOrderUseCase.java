package com.dluxe.manager.application.usecase;

import com.dluxe.manager.application.ports.QuoteRepository;
import com.dluxe.manager.application.ports.WorkOrderRepository;
import com.dluxe.manager.domain.model.QuoteStatus;
import com.dluxe.manager.domain.model.WorkOrder;
import java.util.UUID;

public final class ConvertQuoteToWorkOrderUseCase {
    private final QuoteRepository quoteRepository;
    private final WorkOrderRepository workOrderRepository;

    public ConvertQuoteToWorkOrderUseCase(QuoteRepository quoteRepository, WorkOrderRepository workOrderRepository) {
        this.quoteRepository = quoteRepository;
        this.workOrderRepository = workOrderRepository;
    }

    public WorkOrder execute(UUID quoteId) {
        var quote = quoteRepository.findById(quoteId)
                .orElseThrow(() -> new IllegalArgumentException("Quote not found"));

        quoteRepository.save(quote.withStatus(QuoteStatus.CONVERTED));
        return workOrderRepository.save(WorkOrder.fromQuote(quote));
    }
}
