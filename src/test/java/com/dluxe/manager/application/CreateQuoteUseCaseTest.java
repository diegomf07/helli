package com.dluxe.manager.application;

import com.dluxe.manager.application.dto.CreateCustomerRequest;
import com.dluxe.manager.application.dto.CreateQuoteLineRequest;
import com.dluxe.manager.application.dto.CreateQuoteRequest;
import com.dluxe.manager.application.dto.CreateServiceRequest;
import com.dluxe.manager.application.dto.RegisterVehicleRequest;
import com.dluxe.manager.application.usecase.CreateCustomerUseCase;
import com.dluxe.manager.application.usecase.CreateQuoteUseCase;
import com.dluxe.manager.application.usecase.CreateServiceUseCase;
import com.dluxe.manager.application.usecase.CreateVehicleUseCase;
import com.dluxe.manager.application.usecase.ConvertQuoteToWorkOrderUseCase;
import com.dluxe.manager.infrastructure.memory.InMemoryCustomerRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryQuoteRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryServiceRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryVehicleRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryWorkOrderRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import static com.dluxe.manager.TestSupport.assertEquals;

public class CreateQuoteUseCaseTest {
    public void testConvertsQuoteIntoWorkOrder() {
        var customers = new InMemoryCustomerRepository();
        var vehicles = new InMemoryVehicleRepository();
        var services = new InMemoryServiceRepository();
        var quotes = new InMemoryQuoteRepository();
        var workOrders = new InMemoryWorkOrderRepository();

        var createCustomer = new CreateCustomerUseCase(customers);
        var createVehicle = new CreateVehicleUseCase(customers, vehicles);
        var createService = new CreateServiceUseCase(services);
        var createQuote = new CreateQuoteUseCase(customers, vehicles, services, quotes);
        var convert = new ConvertQuoteToWorkOrderUseCase(quotes, workOrders);

        var customer = createCustomer.execute(new CreateCustomerRequest(
                "Daniel Ruiz",
                "+523312345679",
                "daniel@example.com",
                Set.of("Empresa")
        ));
        var vehicle = createVehicle.execute(new RegisterVehicleRequest(
                customer.id(),
                "Honda",
                "Civic",
                "Sport",
                2023,
                "Negro",
                "Jalisco",
                "2HGEJ6672WH123456",
                "JAL-123-B",
                1000
        ));
        var service = createService.execute(new CreateServiceRequest(
                "Lavado premium",
                "Interior y exterior",
                new BigDecimal("500.00"),
                90
        ));

        var quote = createQuote.execute(new CreateQuoteRequest(
                customer.id(),
                vehicle.id(),
                List.of(new CreateQuoteLineRequest(service.id())),
                "Cotizacion inicial"
        ));

        var workOrder = convert.execute(quote.id());

        assertEquals(1, workOrders.findAll().size());
        assertEquals(quote.id(), workOrder.quoteId());
        assertEquals(1, workOrder.lines().size());
    }
}
