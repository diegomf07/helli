package com.dluxe.manager.presentation;

import com.dluxe.manager.application.usecase.GenerateDashboardSummaryUseCase;
import com.dluxe.manager.application.ports.CustomerRepository;
import com.dluxe.manager.application.ports.QuoteRepository;
import com.dluxe.manager.application.ports.ServiceRepository;
import com.dluxe.manager.application.ports.VehicleRepository;
import com.dluxe.manager.application.ports.WorkOrderRepository;
import java.util.Arrays;

public final class ConsoleApplication {
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final ServiceRepository serviceRepository;
    private final QuoteRepository quoteRepository;
    private final WorkOrderRepository workOrderRepository;
    private final GenerateDashboardSummaryUseCase generateDashboardSummaryUseCase;

    public ConsoleApplication(
            CustomerRepository customerRepository,
            VehicleRepository vehicleRepository,
            ServiceRepository serviceRepository,
            QuoteRepository quoteRepository,
            WorkOrderRepository workOrderRepository,
            GenerateDashboardSummaryUseCase generateDashboardSummaryUseCase
    ) {
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
        this.serviceRepository = serviceRepository;
        this.quoteRepository = quoteRepository;
        this.workOrderRepository = workOrderRepository;
        this.generateDashboardSummaryUseCase = generateDashboardSummaryUseCase;
    }

    public void run(String[] args) {
        System.out.println("DLUXE Manager");
        System.out.println("Version 0.1.0");
        System.out.println("Args: " + Arrays.toString(args));
        var summary = generateDashboardSummaryUseCase.execute();
        System.out.println("Clientes: " + summary.customers());
        System.out.println("Vehiculos: " + summary.vehicles());
        System.out.println("Cotizaciones: " + summary.quotes());
        System.out.println("Ordenes de trabajo: " + summary.workOrders());
        System.out.println("Ingresos estimados: " + summary.quotedRevenue());
        System.out.println();
        System.out.println("Repositorio local listo.");
        System.out.println("Clientes cargados: " + customerRepository.findAll().size());
        System.out.println("Vehiculos cargados: " + vehicleRepository.findAll().size());
        System.out.println("Servicios cargados: " + serviceRepository.findAll().size());
        System.out.println("Cotizaciones cargadas: " + quoteRepository.findAll().size());
        System.out.println("Ordenes cargadas: " + workOrderRepository.findAll().size());
        System.out.println();
        System.out.println("Casos de uso disponibles: crear cliente, editar cliente, eliminar cliente, registrar vehiculo, crear servicio, crear cotizacion.");
        System.out.println("Demo completa.");
    }
}
