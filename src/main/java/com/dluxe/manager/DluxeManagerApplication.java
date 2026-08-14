package com.dluxe.manager;

import com.dluxe.manager.application.dto.CreateCustomerRequest;
import com.dluxe.manager.application.dto.CreateQuoteLineRequest;
import com.dluxe.manager.application.dto.CreateQuoteRequest;
import com.dluxe.manager.application.dto.CreateServiceRequest;
import com.dluxe.manager.application.dto.RegisterVehicleRequest;
import com.dluxe.manager.application.usecase.CreateCustomerUseCase;
import com.dluxe.manager.application.usecase.CreateQuoteUseCase;
import com.dluxe.manager.application.usecase.CreateServiceUseCase;
import com.dluxe.manager.application.usecase.CreateVehicleUseCase;
import com.dluxe.manager.application.usecase.DeleteCustomerUseCase;
import com.dluxe.manager.application.usecase.GenerateDashboardSummaryUseCase;
import com.dluxe.manager.application.usecase.ConvertQuoteToWorkOrderUseCase;
import com.dluxe.manager.application.usecase.UpdateCustomerUseCase;
import com.dluxe.manager.infrastructure.memory.InMemoryCustomerRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryQuoteRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryServiceRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryVehicleRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryWorkOrderRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public final class DluxeManagerApplication {

    public static void main(String[] args) {
        var customers = new InMemoryCustomerRepository();
        var vehicles = new InMemoryVehicleRepository();
        var services = new InMemoryServiceRepository();
        var quotes = new InMemoryQuoteRepository();
        var workOrders = new InMemoryWorkOrderRepository();

        var createCustomer = new CreateCustomerUseCase(customers);
        var updateCustomer = new UpdateCustomerUseCase(customers);
        var deleteCustomer = new DeleteCustomerUseCase(customers);
        var createVehicle = new CreateVehicleUseCase(customers, vehicles);
        var createService = new CreateServiceUseCase(services);
        var createQuote = new CreateQuoteUseCase(customers, vehicles, services, quotes);
        var convertQuoteToWorkOrder = new ConvertQuoteToWorkOrderUseCase(quotes, workOrders);
        var generateSummary = new GenerateDashboardSummaryUseCase(customers, vehicles, quotes, workOrders);

        DesktopApplication.seedDemoData(createCustomer, createVehicle, createService, createQuote, convertQuoteToWorkOrder);

        var app = new DesktopApplication(
                customers,
                vehicles,
                services,
                quotes,
                workOrders,
                createCustomer,
                updateCustomer,
                deleteCustomer,
                createVehicle,
                createService,
                createQuote,
                convertQuoteToWorkOrder,
                generateSummary
        );
        app.show(args);
    }
}
