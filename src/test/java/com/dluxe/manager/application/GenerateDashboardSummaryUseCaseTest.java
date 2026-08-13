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
import com.dluxe.manager.application.usecase.GenerateDashboardSummaryUseCase;
import com.dluxe.manager.infrastructure.memory.InMemoryCustomerRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryQuoteRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryServiceRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryVehicleRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryWorkOrderRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import static com.dluxe.manager.TestSupport.assertEquals;

public class GenerateDashboardSummaryUseCaseTest {
    public void testReportsCountsAndRevenue() {
        var customers = new InMemoryCustomerRepository();
        var vehicles = new InMemoryVehicleRepository();
        var services = new InMemoryServiceRepository();
        var quotes = new InMemoryQuoteRepository();
        var workOrders = new InMemoryWorkOrderRepository();

        var createCustomer = new CreateCustomerUseCase(customers);
        var createVehicle = new CreateVehicleUseCase(customers, vehicles);
        var createService = new CreateServiceUseCase(services);
        var createQuote = new CreateQuoteUseCase(customers, vehicles, services, quotes);

        var customer = createCustomer.execute(new CreateCustomerRequest(
                "Maria Perez",
                "+523312345670",
                "maria@example.com",
                Set.of()
        ));
        var vehicle = createVehicle.execute(new RegisterVehicleRequest(
                customer.id(),
                "Nissan",
                "Versa",
                "Advance",
                2021,
                "Gris",
                "Jalisco",
                "3N1AB7AP6KY123456",
                "JAL-999-C",
                25000
        ));
        var service = createService.execute(new CreateServiceRequest(
                "Detallado interior",
                "Limpieza profunda",
                new BigDecimal("800.00"),
                120
        ));
        createQuote.execute(new CreateQuoteRequest(
                customer.id(),
                vehicle.id(),
                List.of(new CreateQuoteLineRequest(service.id())),
                "Demo"
        ));

        var summary = new GenerateDashboardSummaryUseCase(customers, vehicles, quotes, workOrders).execute();

        assertEquals(1, summary.customers());
        assertEquals(1, summary.vehicles());
        assertEquals(1, summary.quotes());
        assertEquals("MXN 800.00", summary.quotedRevenue().toString());
    }
}
