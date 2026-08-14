package com.dluxe.manager;

import com.dluxe.manager.application.dto.CreateCustomerRequest;
import com.dluxe.manager.application.dto.CreateQuoteLineRequest;
import com.dluxe.manager.application.dto.CreateQuoteRequest;
import com.dluxe.manager.application.dto.CreateServiceRequest;
import com.dluxe.manager.application.dto.RegisterVehicleRequest;
import com.dluxe.manager.application.usecase.ConvertQuoteToWorkOrderUseCase;
import com.dluxe.manager.application.usecase.CreateCustomerUseCase;
import com.dluxe.manager.application.usecase.CreateQuoteUseCase;
import com.dluxe.manager.application.usecase.CreateServiceUseCase;
import com.dluxe.manager.application.usecase.CreateVehicleUseCase;
import com.dluxe.manager.application.usecase.DeleteCustomerUseCase;
import com.dluxe.manager.application.usecase.GenerateDashboardSummaryUseCase;
import com.dluxe.manager.application.usecase.UpdateCustomerUseCase;
import com.dluxe.manager.infrastructure.memory.InMemoryCustomerRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryQuoteRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryServiceRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryVehicleRepository;
import com.dluxe.manager.infrastructure.memory.InMemoryWorkOrderRepository;
import com.dluxe.manager.presentation.MainFrame;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public final class DesktopApplication {
    private final InMemoryCustomerRepository customers;
    private final InMemoryVehicleRepository vehicles;
    private final InMemoryServiceRepository services;
    private final InMemoryQuoteRepository quotes;
    private final InMemoryWorkOrderRepository workOrders;
    private final CreateCustomerUseCase createCustomer;
    private final UpdateCustomerUseCase updateCustomer;
    private final DeleteCustomerUseCase deleteCustomer;
    private final CreateVehicleUseCase createVehicle;
    private final CreateServiceUseCase createService;
    private final CreateQuoteUseCase createQuote;
    private final ConvertQuoteToWorkOrderUseCase convertQuoteToWorkOrder;
    private final GenerateDashboardSummaryUseCase generateSummary;

    public DesktopApplication(
            InMemoryCustomerRepository customers,
            InMemoryVehicleRepository vehicles,
            InMemoryServiceRepository services,
            InMemoryQuoteRepository quotes,
            InMemoryWorkOrderRepository workOrders,
            CreateCustomerUseCase createCustomer,
            UpdateCustomerUseCase updateCustomer,
            DeleteCustomerUseCase deleteCustomer,
            CreateVehicleUseCase createVehicle,
            CreateServiceUseCase createService,
            CreateQuoteUseCase createQuote,
            ConvertQuoteToWorkOrderUseCase convertQuoteToWorkOrder,
            GenerateDashboardSummaryUseCase generateSummary
    ) {
        this.customers = customers;
        this.vehicles = vehicles;
        this.services = services;
        this.quotes = quotes;
        this.workOrders = workOrders;
        this.createCustomer = createCustomer;
        this.updateCustomer = updateCustomer;
        this.deleteCustomer = deleteCustomer;
        this.createVehicle = createVehicle;
        this.createService = createService;
        this.createQuote = createQuote;
        this.convertQuoteToWorkOrder = convertQuoteToWorkOrder;
        this.generateSummary = generateSummary;
    }

    public void show(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Keep the app usable even if the system look and feel is unavailable.
            }
            var frame = new MainFrame(
                    args,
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
            frame.setVisible(true);
        });
    }

    public static void seedDemoData(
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
