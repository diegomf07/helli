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
import com.dluxe.manager.presentation.ConsoleApplication;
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

        seedDemoData(createCustomer, createVehicle, createService, createQuote, convertQuoteToWorkOrder);

        var console = new ConsoleApplication(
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
        console.run(args);
    }

    private static void seedDemoData(
            CreateCustomerUseCase createCustomer,
            CreateVehicleUseCase createVehicle,
            CreateServiceUseCase createService,
            CreateQuoteUseCase createQuote,
            ConvertQuoteToWorkOrderUseCase convertQuoteToWorkOrder
    ) {
        var customer = createCustomer.execute(new CreateCustomerRequest(
                "DLUXE CarDetail GDL",
                "+52 33 1234 5678",
                "contacto@dluxe.mx",
                Set.of("VIP", "Empresa")
        ));

        var vehicle = createVehicle.execute(new RegisterVehicleRequest(
                customer.id(),
                "Toyota",
                "Corolla",
                "SE",
                2022,
                "Blanco",
                "Jalisco",
                "1HGBH41JXMN109186",
                "JKC-742-A",
                48250
        ));

        var lavado = createService.execute(new CreateServiceRequest(
                "Lavado Premium",
                "Servicio exterior e interior con acabado premium",
                new BigDecimal("650.00"),
                90
        ));

        var polish = createService.execute(new CreateServiceRequest(
                "Pulido y cera",
                "Correccion ligera y proteccion final",
                new BigDecimal("1450.00"),
                180
        ));

        var quote = createQuote.execute(new CreateQuoteRequest(
                customer.id(),
                vehicle.id(),
                List.of(
                        new CreateQuoteLineRequest(lavado.id()),
                        new CreateQuoteLineRequest(polish.id())
                ),
                "Cotizacion demo para mostrar el flujo base"
        ));

        convertQuoteToWorkOrder.execute(quote.id());
    }
}
