package com.dluxe.manager.presentation;

import com.dluxe.manager.application.dto.CreateCustomerRequest;
import com.dluxe.manager.application.dto.CreateQuoteLineRequest;
import com.dluxe.manager.application.dto.CreateQuoteRequest;
import com.dluxe.manager.application.dto.CreateServiceRequest;
import com.dluxe.manager.application.dto.RegisterVehicleRequest;
import com.dluxe.manager.application.dto.UpdateCustomerRequest;
import com.dluxe.manager.application.ports.CustomerRepository;
import com.dluxe.manager.application.ports.QuoteRepository;
import com.dluxe.manager.application.ports.ServiceRepository;
import com.dluxe.manager.application.ports.VehicleRepository;
import com.dluxe.manager.application.ports.WorkOrderRepository;
import com.dluxe.manager.application.usecase.ConvertQuoteToWorkOrderUseCase;
import com.dluxe.manager.application.usecase.CreateCustomerUseCase;
import com.dluxe.manager.application.usecase.CreateQuoteUseCase;
import com.dluxe.manager.application.usecase.CreateServiceUseCase;
import com.dluxe.manager.application.usecase.CreateVehicleUseCase;
import com.dluxe.manager.application.usecase.DeleteCustomerUseCase;
import com.dluxe.manager.application.usecase.GenerateDashboardSummaryUseCase;
import com.dluxe.manager.application.usecase.UpdateCustomerUseCase;
import com.dluxe.manager.domain.model.Customer;
import com.dluxe.manager.domain.model.ServiceItem;
import com.dluxe.manager.domain.model.Vehicle;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.UUID;

public final class ConsoleApplication {
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final ServiceRepository serviceRepository;
    private final QuoteRepository quoteRepository;
    private final WorkOrderRepository workOrderRepository;
    private final CreateCustomerUseCase createCustomerUseCase;
    private final UpdateCustomerUseCase updateCustomerUseCase;
    private final DeleteCustomerUseCase deleteCustomerUseCase;
    private final CreateVehicleUseCase createVehicleUseCase;
    private final CreateServiceUseCase createServiceUseCase;
    private final CreateQuoteUseCase createQuoteUseCase;
    private final ConvertQuoteToWorkOrderUseCase convertQuoteToWorkOrderUseCase;
    private final GenerateDashboardSummaryUseCase generateDashboardSummaryUseCase;
    private final Scanner scanner;
    private final PrintStream out;

    public ConsoleApplication(
            CustomerRepository customerRepository,
            VehicleRepository vehicleRepository,
            ServiceRepository serviceRepository,
            QuoteRepository quoteRepository,
            WorkOrderRepository workOrderRepository,
            CreateCustomerUseCase createCustomerUseCase,
            UpdateCustomerUseCase updateCustomerUseCase,
            DeleteCustomerUseCase deleteCustomerUseCase,
            CreateVehicleUseCase createVehicleUseCase,
            CreateServiceUseCase createServiceUseCase,
            CreateQuoteUseCase createQuoteUseCase,
            ConvertQuoteToWorkOrderUseCase convertQuoteToWorkOrderUseCase,
            GenerateDashboardSummaryUseCase generateDashboardSummaryUseCase
    ) {
        this(customerRepository, vehicleRepository, serviceRepository, quoteRepository, workOrderRepository,
                createCustomerUseCase, updateCustomerUseCase, deleteCustomerUseCase, createVehicleUseCase,
                createServiceUseCase, createQuoteUseCase, convertQuoteToWorkOrderUseCase, generateDashboardSummaryUseCase,
                new Scanner(System.in), System.out);
    }

    public ConsoleApplication(
            CustomerRepository customerRepository,
            VehicleRepository vehicleRepository,
            ServiceRepository serviceRepository,
            QuoteRepository quoteRepository,
            WorkOrderRepository workOrderRepository,
            CreateCustomerUseCase createCustomerUseCase,
            UpdateCustomerUseCase updateCustomerUseCase,
            DeleteCustomerUseCase deleteCustomerUseCase,
            CreateVehicleUseCase createVehicleUseCase,
            CreateServiceUseCase createServiceUseCase,
            CreateQuoteUseCase createQuoteUseCase,
            ConvertQuoteToWorkOrderUseCase convertQuoteToWorkOrderUseCase,
            GenerateDashboardSummaryUseCase generateDashboardSummaryUseCase,
            Scanner scanner,
            PrintStream out
    ) {
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
        this.serviceRepository = serviceRepository;
        this.quoteRepository = quoteRepository;
        this.workOrderRepository = workOrderRepository;
        this.createCustomerUseCase = createCustomerUseCase;
        this.updateCustomerUseCase = updateCustomerUseCase;
        this.deleteCustomerUseCase = deleteCustomerUseCase;
        this.createVehicleUseCase = createVehicleUseCase;
        this.createServiceUseCase = createServiceUseCase;
        this.createQuoteUseCase = createQuoteUseCase;
        this.convertQuoteToWorkOrderUseCase = convertQuoteToWorkOrderUseCase;
        this.generateDashboardSummaryUseCase = generateDashboardSummaryUseCase;
        this.scanner = scanner;
        this.out = out;
    }

    public void run(String[] args) {
        out.println("DLUXE Manager");
        out.println("Version 0.1.0");
        out.println("Args: " + Arrays.toString(args));
        out.println("Demo cargada con datos iniciales.");

        boolean running = true;
        while (running) {
            printMenu();
            int option = readInt("Opcion");
            switch (option) {
                case 1 -> showDashboard();
                case 2 -> listCustomers();
                case 3 -> createCustomer();
                case 4 -> updateCustomer();
                case 5 -> deleteCustomer();
                case 6 -> listVehicles();
                case 7 -> registerVehicle();
                case 8 -> listServices();
                case 9 -> createService();
                case 10 -> listQuotes();
                case 11 -> createQuote();
                case 12 -> convertQuoteToWorkOrder();
                case 13 -> listWorkOrders();
                case 0 -> {
                    running = false;
                    out.println("Saliendo de DLUXE Manager...");
                }
                default -> out.println("Opcion invalida.");
            }
            out.println();
        }
    }

    private void printMenu() {
        out.println("========================================");
        out.println("1. Ver resumen");
        out.println("2. Listar clientes");
        out.println("3. Crear cliente");
        out.println("4. Editar cliente");
        out.println("5. Eliminar cliente");
        out.println("6. Listar vehiculos");
        out.println("7. Registrar vehiculo");
        out.println("8. Listar servicios");
        out.println("9. Crear servicio");
        out.println("10. Listar cotizaciones");
        out.println("11. Crear cotizacion");
        out.println("12. Convertir cotizacion a orden");
        out.println("13. Listar ordenes");
        out.println("0. Salir");
        out.println("========================================");
    }

    private void showDashboard() {
        var summary = generateDashboardSummaryUseCase.execute();
        out.println("Clientes: " + summary.customers());
        out.println("Vehiculos: " + summary.vehicles());
        out.println("Cotizaciones: " + summary.quotes());
        out.println("Ordenes de trabajo: " + summary.workOrders());
        out.println("Ingresos estimados: " + summary.quotedRevenue());
    }

    private void listCustomers() {
        out.println("Clientes:");
        customerRepository.findAll().forEach(customer -> out.println(formatCustomer(customer)));
    }

    private void createCustomer() {
        var name = readLine("Nombre");
        var phone = readLine("Telefono");
        var email = readLine("Correo");
        var labels = readLabels("Etiquetas separadas por coma");
        var customer = createCustomerUseCase.execute(new CreateCustomerRequest(name, phone, email, labels));
        out.println("Cliente creado: " + formatCustomer(customer));
    }

    private void updateCustomer() {
        var id = readUuid("ID del cliente");
        var current = customerRepository.findById(id).orElse(null);
        if (current == null) {
            out.println("Cliente no encontrado.");
            return;
        }
        var name = readLineDefault("Nombre", current.name());
        var phone = readLineDefault("Telefono", current.phoneNumber().value());
        var email = readLineDefault("Correo", current.emailAddress().value());
        var labels = readLabelsOrDefault("Etiquetas separadas por coma", current.labels());
        var updated = updateCustomerUseCase.execute(new UpdateCustomerRequest(id, name, phone, email, labels));
        out.println("Cliente actualizado: " + formatCustomer(updated));
    }

    private void deleteCustomer() {
        var id = readUuid("ID del cliente");
        deleteCustomerUseCase.execute(id);
        out.println("Cliente eliminado.");
    }

    private void listVehicles() {
        out.println("Vehiculos:");
        vehicleRepository.findAll().forEach(vehicle -> out.println(formatVehicle(vehicle)));
    }

    private void registerVehicle() {
        var customerId = readUuid("ID del cliente propietario");
        var make = readLine("Marca");
        var model = readLine("Modelo");
        var version = readLine("Version");
        var year = readInt("Anio");
        var color = readLine("Color");
        var state = readLine("Estado");
        var vin = readLine("VIN");
        var plate = readLine("Placas");
        var mileage = readLong("Kilometraje");
        var vehicle = createVehicleUseCase.execute(new RegisterVehicleRequest(
                customerId, make, model, version, year, color, state, vin, plate, mileage
        ));
        out.println("Vehiculo registrado: " + formatVehicle(vehicle));
    }

    private void listServices() {
        out.println("Servicios:");
        serviceRepository.findAll().forEach(service -> out.println(formatService(service)));
    }

    private void createService() {
        var name = readLine("Nombre");
        var description = readLine("Descripcion");
        var price = readMoney("Precio base");
        var estimatedMinutes = readInt("Tiempo estimado en minutos");
        var service = createServiceUseCase.execute(new CreateServiceRequest(name, description, price, estimatedMinutes));
        out.println("Servicio creado: " + formatService(service));
    }

    private void listQuotes() {
        out.println("Cotizaciones:");
        quoteRepository.findAll().forEach(quote -> {
            out.println("ID: " + quote.id());
            out.println("Cliente: " + quote.customerId());
            out.println("Vehiculo: " + quote.vehicleId());
            out.println("Total: " + quote.total());
            out.println("Estado: " + quote.status());
            out.println("Lineas: " + quote.lines().size());
            out.println();
        });
    }

    private void createQuote() {
        var customerId = readUuid("ID del cliente");
        var vehicleId = readUuid("ID del vehiculo");
        var serviceIds = readServiceIds();
        var notes = readLine("Notas");
        var lines = serviceIds.stream().map(CreateQuoteLineRequest::new).toList();
        var quote = createQuoteUseCase.execute(new CreateQuoteRequest(customerId, vehicleId, lines, notes));
        out.println("Cotizacion creada: " + quote.id() + " / Total " + quote.total());
    }

    private void convertQuoteToWorkOrder() {
        var quoteId = readUuid("ID de la cotizacion");
        var workOrder = convertQuoteToWorkOrderUseCase.execute(quoteId);
        out.println("Orden creada: " + workOrder.id() + " desde cotizacion " + workOrder.quoteId());
    }

    private void listWorkOrders() {
        out.println("Ordenes de trabajo:");
        workOrderRepository.findAll().forEach(order -> {
            out.println("ID: " + order.id());
            out.println("Cotizacion: " + order.quoteId());
            out.println("Cliente: " + order.customerId());
            out.println("Vehiculo: " + order.vehicleId());
            out.println("Estado: " + order.status());
            out.println("Total lineas: " + order.lines().size());
            out.println();
        });
    }

    private String formatCustomer(Customer customer) {
        return customer.id() + " | " + customer.name() + " | " + customer.phoneNumber().value() + " | " + customer.emailAddress().value();
    }

    private String formatVehicle(Vehicle vehicle) {
        return vehicle.id() + " | " + vehicle.make() + " " + vehicle.model() + " " + vehicle.version() + " | " + vehicle.licensePlate().value();
    }

    private String formatService(ServiceItem service) {
        return service.id() + " | " + service.name() + " | " + service.basePrice();
    }

    private Set<String> readLabels(String prompt) {
        var line = readLine(prompt);
        if (line.isBlank()) {
            return Set.of();
        }
        return Arrays.stream(line.split(","))
                .map(String::trim)
                .filter(value -> !value.isBlank())
                .collect(java.util.stream.Collectors.toCollection(LinkedHashSet::new));
    }

    private Set<String> readLabelsOrDefault(String prompt, Set<String> fallback) {
        var fallbackText = String.join(", ", fallback);
        var line = readLineDefault(prompt, fallbackText);
        if (line.isBlank()) {
            return fallback;
        }
        return Arrays.stream(line.split(","))
                .map(String::trim)
                .filter(value -> !value.isBlank())
                .collect(java.util.stream.Collectors.toCollection(LinkedHashSet::new));
    }

    private List<UUID> readServiceIds() {
        out.println("Servicios disponibles:");
        serviceRepository.findAll().forEach(service -> out.println(service.id() + " | " + service.name()));
        var line = readLine("IDs de servicios separados por coma");
        return Arrays.stream(line.split(","))
                .map(String::trim)
                .filter(value -> !value.isBlank())
                .map(UUID::fromString)
                .toList();
    }

    private String readLine(String label) {
        out.print(label + ": ");
        out.flush();
        return scanner.nextLine().trim();
    }

    private String readLineDefault(String label, String fallback) {
        out.print(label + " [" + fallback + "]: ");
        out.flush();
        var value = scanner.nextLine().trim();
        return value.isBlank() ? fallback : value;
    }

    private int readInt(String label) {
        while (true) {
            try {
                return Integer.parseInt(readLine(label));
            } catch (NumberFormatException exception) {
                out.println("Ingresa un numero entero valido.");
            }
        }
    }

    private long readLong(String label) {
        while (true) {
            try {
                return Long.parseLong(readLine(label));
            } catch (NumberFormatException exception) {
                out.println("Ingresa un numero valido.");
            }
        }
    }

    private BigDecimal readMoney(String label) {
        while (true) {
            try {
                return new BigDecimal(readLine(label));
            } catch (NumberFormatException exception) {
                out.println("Ingresa un precio valido, por ejemplo 650.00");
            }
        }
    }

    private UUID readUuid(String label) {
        while (true) {
            try {
                return UUID.fromString(readLine(label));
            } catch (IllegalArgumentException exception) {
                out.println("Ingresa un UUID valido.");
            }
        }
    }
}
