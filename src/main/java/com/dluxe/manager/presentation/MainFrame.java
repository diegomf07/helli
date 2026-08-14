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
import com.dluxe.manager.domain.model.Quote;
import com.dluxe.manager.domain.model.ServiceItem;
import com.dluxe.manager.domain.model.Vehicle;
import com.dluxe.manager.domain.model.WorkOrder;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public final class MainFrame extends JFrame {
    private final String[] args;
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
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel content = new JPanel(cardLayout);
    private final JComboBox<Section> sectionSelector = new JComboBox<>(Section.values());
    private final JLabel status = new JLabel("Listo");
    private final JLabel customerMetricValue = metricValueLabel();
    private final JLabel vehicleMetricValue = metricValueLabel();
    private final JLabel quoteMetricValue = metricValueLabel();
    private final JLabel workOrderMetricValue = metricValueLabel();
    private final DefaultTableModel customerModel = tableModel("ID", "Nombre", "Telefono", "Correo", "Etiquetas");
    private final DefaultTableModel vehicleModel = tableModel("ID", "Cliente", "Marca", "Modelo", "Version", "Placas");
    private final DefaultTableModel serviceModel = tableModel("ID", "Servicio", "Precio", "Minutos");
    private final DefaultTableModel quoteModel = tableModel("ID", "Cliente", "Vehiculo", "Total", "Estado");
    private final DefaultTableModel workOrderModel = tableModel("ID", "Cotizacion", "Cliente", "Vehiculo", "Estado");
    private final JTextArea customerDetailArea = textArea();
    private final JTextArea vehicleDetailArea = textArea();
    private final JTextArea serviceDetailArea = textArea();
    private final JTextArea quoteDetailArea = textArea();
    private final JTextArea workOrderDetailArea = textArea();
    private final JTable customerTable = table(customerModel);
    private final JTable vehicleTable = table(vehicleModel);
    private final JTable serviceTable = table(serviceModel);
    private final JTable quoteTable = table(quoteModel);
    private final JTable workOrderTable = table(workOrderModel);

    public MainFrame(
            String[] args,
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
        this.args = args;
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

        configureFrame();
        buildUi();
        refreshAll();
    }

    private void configureFrame() {
        setTitle("DLUXE Manager");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1440, 900);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(0xF4F5F7));
    }

    private void buildUi() {
        setLayout(new BorderLayout());
        add(buildHeader(), BorderLayout.NORTH);
        add(buildSidebar(), BorderLayout.WEST);
        add(buildContent(), BorderLayout.CENTER);
        add(buildStatusBar(), BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        var panel = roundedPanel(new BorderLayout(18, 18));
        panel.setBorder(new EmptyBorder(18, 24, 18, 24));
        panel.setBackground(new Color(0xF8FAFC));

        var titleBlock = new JPanel(new GridLayout(2, 1));
        titleBlock.setOpaque(false);
        var title = new JLabel("DLUXE Manager");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 26f));
        var subtitle = new JLabel("Gestion de clientes, vehiculos, cotizaciones y ordenes de trabajo");
        subtitle.setForeground(new Color(0x6B7280));
        titleBlock.add(title);
        titleBlock.add(subtitle);

        var controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        controls.setOpaque(false);
        sectionSelector.setPrototypeDisplayValue(Section.ORDENES);
        sectionSelector.addActionListener(e -> showSection((Section) sectionSelector.getSelectedItem()));
        controls.add(sectionSelector);
        controls.add(primaryButton("Nuevo cliente", e -> createCustomer()));
        controls.add(primaryButton("Nueva cotizacion", e -> createQuote()));
        controls.add(primaryButton("Nueva orden", e -> convertQuoteToWorkOrder()));

        panel.add(titleBlock, BorderLayout.WEST);
        panel.add(controls, BorderLayout.EAST);
        return panel;
    }

    private JPanel buildSidebar() {
        var panel = roundedPanel(new GridLayout(0, 1, 8, 8));
        panel.setBorder(new EmptyBorder(24, 16, 24, 16));
        panel.setPreferredSize(new Dimension(230, 0));
        panel.setBackground(new Color(0x111827));

        panel.add(sidebarButton("Dashboard", Section.DASHBOARD));
        panel.add(sidebarButton("Clientes", Section.CLIENTES));
        panel.add(sidebarButton("Vehiculos", Section.VEHICULOS));
        panel.add(sidebarButton("Servicios", Section.SERVICIOS));
        panel.add(sidebarButton("Cotizaciones", Section.COTIZACIONES));
        panel.add(sidebarButton("Ordenes", Section.ORDENES));
        panel.add(new JSeparator());
        panel.add(sidebarButton("Editar cliente", e -> updateCustomer()));
        panel.add(sidebarButton("Eliminar cliente", e -> deleteCustomer()));
        panel.add(sidebarButton("Refrescar", e -> refreshAll()));
        return panel;
    }

    private JPanel buildContent() {
        content.setBorder(new EmptyBorder(20, 20, 20, 20));
        content.setOpaque(false);
        content.add(buildDashboardCard(), Section.DASHBOARD.name());
        content.add(buildEntityCard("Clientes", customerTable, customerDetailArea, this::showCustomerDetails), Section.CLIENTES.name());
        content.add(buildEntityCard("Vehiculos", vehicleTable, vehicleDetailArea, this::showVehicleDetails), Section.VEHICULOS.name());
        content.add(buildEntityCard("Servicios", serviceTable, serviceDetailArea, this::showServiceDetails), Section.SERVICIOS.name());
        content.add(buildEntityCard("Cotizaciones", quoteTable, quoteDetailArea, this::showQuoteDetails), Section.COTIZACIONES.name());
        content.add(buildEntityCard("Ordenes", workOrderTable, workOrderDetailArea, this::showWorkOrderDetails), Section.ORDENES.name());
        showSection(Section.DASHBOARD);
        return content;
    }

    private JPanel buildDashboardCard() {
        var panel = roundedPanel(new BorderLayout(16, 16));
        panel.setBorder(new EmptyBorder(24, 24, 24, 24));
        panel.add(metricsGrid(), BorderLayout.NORTH);
        var intro = new JLabel("Tu operacion comienza aqui");
        intro.setFont(intro.getFont().deriveFont(Font.BOLD, 24f));
        panel.add(intro, BorderLayout.CENTER);
        return panel;
    }

    private JPanel metricsGrid() {
        var grid = new JPanel(new GridLayout(1, 4, 16, 16));
        grid.setOpaque(false);
        grid.add(metricCard("Clientes", customerMetricValue));
        grid.add(metricCard("Vehiculos", vehicleMetricValue));
        grid.add(metricCard("Cotizaciones", quoteMetricValue));
        grid.add(metricCard("Ordenes", workOrderMetricValue));
        return grid;
    }

    private void refreshDashboardMetrics() {
        var summary = generateDashboardSummaryUseCase.execute();
        customerMetricValue.setText(Long.toString(summary.customers()));
        vehicleMetricValue.setText(Long.toString(summary.vehicles()));
        quoteMetricValue.setText(Long.toString(summary.quotes()));
        workOrderMetricValue.setText(Long.toString(summary.workOrders()));
    }

    private JPanel metricCard(String label, JLabel valueLabel) {
        var panel = roundedPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);
        var title = new JLabel(label);
        title.setForeground(new Color(0x6B7280));
        valueLabel.setFont(valueLabel.getFont().deriveFont(Font.BOLD, 32f));
        valueLabel.setText(valueLabel.getText() == null || valueLabel.getText().isBlank() ? "0" : valueLabel.getText());
        panel.add(title, BorderLayout.NORTH);
        panel.add(valueLabel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildEntityCard(String title, JTable table, JTextArea details, Runnable detailLoader) {
        var panel = roundedPanel(new BorderLayout(16, 16));
        panel.setBorder(new EmptyBorder(18, 18, 18, 18));
        panel.add(header(title), BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        details.setRows(8);
        details.setEditable(false);
        panel.add(new JScrollPane(details), BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                detailLoader.run();
            }
        });

        return panel;
    }

    private JPanel header(String title) {
        var panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        var label = new JLabel(title);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 24f));
        var actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);
        actions.add(primaryButton("Nuevo", e -> handleCreateForSection(title)));
        actions.add(primaryButton("Refrescar", e -> refreshAll()));
        panel.add(label, BorderLayout.WEST);
        panel.add(actions, BorderLayout.EAST);
        return panel;
    }

    private JPanel buildStatusBar() {
        var panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(8, 16, 8, 16));
        panel.setBackground(new Color(0xF8FAFC));
        panel.add(status, BorderLayout.WEST);
        panel.add(new JLabel("Args: " + Arrays.toString(args)), BorderLayout.EAST);
        return panel;
    }

    private void handleCreateForSection(String title) {
        switch (title) {
            case "Clientes" -> createCustomer();
            case "Vehiculos" -> registerVehicle();
            case "Servicios" -> createService();
            case "Cotizaciones" -> createQuote();
            case "Ordenes" -> convertQuoteToWorkOrder();
            default -> refreshAll();
        }
    }

    private void showSection(Section section) {
        if (section == null) {
            return;
        }
        cardLayout.show(content, section.name());
        if (sectionSelector.getSelectedItem() != section) {
            sectionSelector.setSelectedItem(section);
        }
        status.setText("Seccion: " + section.label);
    }

    private void refreshAll() {
        refreshCustomers();
        refreshVehicles();
        refreshServices();
        refreshQuotes();
        refreshWorkOrders();
        refreshDashboardMetrics();
        showSection((Section) sectionSelector.getSelectedItem());
    }

    private void refreshCustomers() {
        reload(customerModel, customerRepository.findAll().stream()
                .map(customer -> new Object[] {
                        customer.id(),
                        customer.name(),
                        customer.phoneNumber().value(),
                        customer.emailAddress().value(),
                        String.join(", ", customer.labels())
                })
                .toList());
    }

    private void refreshVehicles() {
        reload(vehicleModel, vehicleRepository.findAll().stream()
                .map(vehicle -> new Object[] {
                        vehicle.id(),
                        vehicle.customerId(),
                        vehicle.make(),
                        vehicle.model(),
                        vehicle.version(),
                        vehicle.licensePlate().value()
                })
                .toList());
    }

    private void refreshServices() {
        reload(serviceModel, serviceRepository.findAll().stream()
                .map(service -> new Object[] {
                        service.id(),
                        service.name(),
                        service.basePrice(),
                        service.estimatedMinutes()
                })
                .toList());
    }

    private void refreshQuotes() {
        reload(quoteModel, quoteRepository.findAll().stream()
                .map(quote -> new Object[] {
                        quote.id(),
                        quote.customerId(),
                        quote.vehicleId(),
                        quote.total(),
                        quote.status()
                })
                .toList());
    }

    private void refreshWorkOrders() {
        reload(workOrderModel, workOrderRepository.findAll().stream()
                .map(order -> new Object[] {
                        order.id(),
                        order.quoteId(),
                        order.customerId(),
                        order.vehicleId(),
                        order.status()
                })
                .toList());
    }

    private void reload(DefaultTableModel model, List<Object[]> rows) {
        model.setRowCount(0);
        rows.forEach(model::addRow);
    }

    private void createCustomer() {
        var dialog = customerDialog(null);
        dialog.ifPresent(request -> {
            createCustomerUseCase.execute(request);
            refreshAll();
            status.setText("Cliente creado");
        });
    }

    private void updateCustomer() {
        var selected = selectedCustomer();
        if (selected == null) {
            info("Selecciona un cliente.");
            return;
        }
        var dialog = customerDialog(selected);
        dialog.ifPresent(request -> {
            updateCustomerUseCase.execute(new UpdateCustomerRequest(
                    selected.id(),
                    request.name(),
                    request.phone(),
                    request.email(),
                    request.labels()
            ));
            refreshAll();
            status.setText("Cliente actualizado");
        });
    }

    private void deleteCustomer() {
        var selected = selectedCustomer();
        if (selected == null) {
            info("Selecciona un cliente.");
            return;
        }
        if (confirm("Eliminar cliente " + selected.name() + "?")) {
            deleteCustomerUseCase.execute(selected.id());
            refreshAll();
            status.setText("Cliente eliminado");
        }
    }

    private void registerVehicle() {
        var dialog = vehicleDialog();
        dialog.ifPresent(request -> {
            createVehicleUseCase.execute(request);
            refreshAll();
            status.setText("Vehiculo registrado");
        });
    }

    private void createService() {
        var dialog = serviceDialog();
        dialog.ifPresent(request -> {
            createServiceUseCase.execute(request);
            refreshAll();
            status.setText("Servicio creado");
        });
    }

    private void createQuote() {
        var dialog = quoteDialog();
        dialog.ifPresent(request -> {
            createQuoteUseCase.execute(request);
            refreshAll();
            status.setText("Cotizacion creada");
        });
    }

    private void convertQuoteToWorkOrder() {
        var quote = selectedQuote();
        if (quote == null) {
            info("Selecciona una cotizacion.");
            return;
        }
        convertQuoteToWorkOrderUseCase.execute(quote.id());
        refreshAll();
        status.setText("Orden creada desde cotizacion");
    }

    private void showCustomerDetails() {
        var customer = selectedCustomer();
        customerDetailArea.setText(customer == null ? "" : "Cliente:\n" + customer.id() + "\n" + customer.name() + "\n" + customer.phoneNumber().value() + "\n" + customer.emailAddress().value() + "\nEtiquetas: " + String.join(", ", customer.labels()));
    }

    private void showVehicleDetails() {
        var vehicle = selectedVehicle();
        vehicleDetailArea.setText(vehicle == null ? "" : "Vehiculo:\n" + vehicle.id() + "\n" + vehicle.make() + " " + vehicle.model() + " " + vehicle.version() + "\nPlacas: " + vehicle.licensePlate().value() + "\nVIN: " + vehicle.vin().value());
    }

    private void showServiceDetails() {
        var service = selectedService();
        serviceDetailArea.setText(service == null ? "" : "Servicio:\n" + service.id() + "\n" + service.name() + "\nPrecio: " + service.basePrice() + "\nMinutos: " + service.estimatedMinutes());
    }

    private void showQuoteDetails() {
        var quote = selectedQuote();
        quoteDetailArea.setText(quote == null ? "" : "Cotizacion:\n" + quote.id() + "\nTotal: " + quote.total() + "\nEstado: " + quote.status() + "\nLineas: " + quote.lines().stream().map(line -> line.serviceName() + " x" + line.quantity()).collect(Collectors.joining("\n")));
    }

    private void showWorkOrderDetails() {
        var order = selectedWorkOrder();
        workOrderDetailArea.setText(order == null ? "" : "Orden:\n" + order.id() + "\nCotizacion: " + order.quoteId() + "\nEstado: " + order.status() + "\nLineas: " + order.lines().size());
    }

    private Customer selectedCustomer() {
        var row = customerTable.getSelectedRow();
        if (row < 0) {
            return null;
        }
        return customerRepository.findAll().get(customerTable.convertRowIndexToModel(row));
    }

    private Vehicle selectedVehicle() {
        var row = vehicleTable.getSelectedRow();
        if (row < 0) {
            return null;
        }
        return vehicleRepository.findAll().get(vehicleTable.convertRowIndexToModel(row));
    }

    private ServiceItem selectedService() {
        var row = serviceTable.getSelectedRow();
        if (row < 0) {
            return null;
        }
        return serviceRepository.findAll().get(serviceTable.convertRowIndexToModel(row));
    }

    private Quote selectedQuote() {
        var row = quoteTable.getSelectedRow();
        if (row < 0) {
            return null;
        }
        return quoteRepository.findAll().get(quoteTable.convertRowIndexToModel(row));
    }

    private WorkOrder selectedWorkOrder() {
        var row = workOrderTable.getSelectedRow();
        if (row < 0) {
            return null;
        }
        return workOrderRepository.findAll().get(workOrderTable.convertRowIndexToModel(row));
    }

    private java.util.Optional<CreateCustomerRequest> customerDialog(Customer initial) {
        var name = textField(initial == null ? "" : initial.name(), 24);
        var phone = textField(initial == null ? "" : initial.phoneNumber().value(), 24);
        var email = textField(initial == null ? "" : initial.emailAddress().value(), 24);
        var labels = textField(initial == null ? "" : String.join(", ", initial.labels()), 24);
        var panel = formPanel(
                "Nombre", name,
                "Telefono", phone,
                "Correo", email,
                "Etiquetas", labels
        );
        var result = JOptionPane.showConfirmDialog(this, panel, initial == null ? "Nuevo cliente" : "Editar cliente", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) {
            return java.util.Optional.empty();
        }
        return java.util.Optional.of(new CreateCustomerRequest(
                name.getText().trim(),
                phone.getText().trim(),
                email.getText().trim(),
                parseLabels(labels.getText())
        ));
    }

    private java.util.Optional<RegisterVehicleRequest> vehicleDialog() {
        var customerCombo = new JComboBox<>(customerRepository.findAll().toArray(Customer[]::new));
        var make = textField("", 18);
        var model = textField("", 18);
        var version = textField("", 18);
        var year = spinner(2022, 1950, 2100, 1);
        var color = textField("", 18);
        var state = textField("", 18);
        var vin = textField("", 18);
        var plate = textField("", 18);
        var mileage = spinner(0, 0, 9999999, 1);
        var panel = formPanel(
                "Cliente", customerCombo,
                "Marca", make,
                "Modelo", model,
                "Version", version,
                "Anio", year,
                "Color", color,
                "Estado", state,
                "VIN", vin,
                "Placas", plate,
                "Kilometraje", mileage
        );
        var result = JOptionPane.showConfirmDialog(this, panel, "Registrar vehiculo", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION || customerCombo.getSelectedItem() == null) {
            return java.util.Optional.empty();
        }
        var customer = (Customer) customerCombo.getSelectedItem();
        return java.util.Optional.of(new RegisterVehicleRequest(
                customer.id(),
                make.getText().trim(),
                model.getText().trim(),
                version.getText().trim(),
                (Integer) year.getValue(),
                color.getText().trim(),
                state.getText().trim(),
                vin.getText().trim(),
                plate.getText().trim(),
                ((Number) mileage.getValue()).longValue()
        ));
    }

    private java.util.Optional<CreateServiceRequest> serviceDialog() {
        var name = textField("", 22);
        var description = textField("", 24);
        var price = textField("650.00", 10);
        var minutes = spinner(90, 1, 5000, 15);
        var panel = formPanel(
                "Nombre", name,
                "Descripcion", description,
                "Precio", price,
                "Minutos", minutes
        );
        var result = JOptionPane.showConfirmDialog(this, panel, "Nuevo servicio", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) {
            return java.util.Optional.empty();
        }
        return java.util.Optional.of(new CreateServiceRequest(
                name.getText().trim(),
                description.getText().trim(),
                new BigDecimal(price.getText().trim()),
                (Integer) minutes.getValue()
        ));
    }

    private java.util.Optional<CreateQuoteRequest> quoteDialog() {
        var customerCombo = new JComboBox<>(customerRepository.findAll().toArray(Customer[]::new));
        var vehicleCombo = new JComboBox<>(vehicleRepository.findAll().toArray(Vehicle[]::new));
        var serviceCombo = new JComboBox<>(serviceRepository.findAll().toArray(ServiceItem[]::new));
        var selectedServices = new DefaultTableModel(new Object[] {"Servicio", "Precio"}, 0);
        var selectedList = new JTable(selectedServices);
        selectedList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        selectedList.setPreferredScrollableViewportSize(new Dimension(420, 120));
        var addService = new JButton("Agregar servicio");
        addService.addActionListener((ActionEvent e) -> {
            var service = (ServiceItem) serviceCombo.getSelectedItem();
            if (service != null) {
                selectedServices.addRow(new Object[] {service.name(), service.basePrice()});
            }
        });
        var removeService = new JButton("Quitar seleccionado");
        removeService.addActionListener((ActionEvent e) -> {
            var row = selectedList.getSelectedRow();
            if (row >= 0) {
                selectedServices.removeRow(row);
            }
        });
        var notes = new JTextArea(4, 28);
        notes.setLineWrap(true);
        notes.setWrapStyleWord(true);
        var panel = new JPanel(new BorderLayout(12, 12));
        panel.add(formPanel(
                "Cliente", customerCombo,
                "Vehiculo", vehicleCombo,
                "Servicio", serviceCombo,
                "Notas", new JScrollPane(notes)
        ), BorderLayout.NORTH);
        var serviceActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        serviceActions.add(addService);
        serviceActions.add(removeService);
        panel.add(serviceActions, BorderLayout.CENTER);
        panel.add(new JScrollPane(selectedList), BorderLayout.SOUTH);
        var result = JOptionPane.showConfirmDialog(this, panel, "Nueva cotizacion", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION || customerCombo.getSelectedItem() == null || vehicleCombo.getSelectedItem() == null || selectedServices.getRowCount() == 0) {
            return java.util.Optional.empty();
        }
        var customer = (Customer) customerCombo.getSelectedItem();
        var vehicle = (Vehicle) vehicleCombo.getSelectedItem();
        var lines = new ArrayList<CreateQuoteLineRequest>();
        for (int i = 0; i < selectedServices.getRowCount(); i++) {
            var serviceName = selectedServices.getValueAt(i, 0).toString();
            serviceRepository.findAll().stream()
                    .filter(service -> service.name().equals(serviceName))
                    .findFirst()
                    .ifPresent(service -> lines.add(new CreateQuoteLineRequest(service.id())));
        }
        return java.util.Optional.of(new CreateQuoteRequest(customer.id(), vehicle.id(), lines, notes.getText().trim()));
    }

    private JLabel label(String text) {
        var label = new JLabel(text);
        label.setHorizontalAlignment(SwingConstants.LEFT);
        return label;
    }

    private JPanel formPanel(Object... items) {
        var panel = new JPanel(new java.awt.GridBagLayout());
        panel.setOpaque(false);
        var constraints = new java.awt.GridBagConstraints();
        constraints.insets = new java.awt.Insets(6, 6, 6, 6);
        constraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        constraints.gridy = 0;
        for (int i = 0; i < items.length; i += 2) {
            constraints.gridx = 0;
            constraints.weightx = 0.25;
            panel.add(label(items[i].toString()), constraints);
            constraints.gridx = 1;
            constraints.weightx = 0.75;
            panel.add((java.awt.Component) items[i + 1], constraints);
            constraints.gridy++;
        }
        return panel;
    }

    private JTextField textField(String value, int columns) {
        var field = new JTextField(value, columns);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xD1D5DB)),
                new EmptyBorder(6, 8, 6, 8)
        ));
        return field;
    }

    private JSpinner spinner(int value, int min, int max, int step) {
        return new JSpinner(new SpinnerNumberModel(value, min, max, step));
    }

    private Set<String> parseLabels(String raw) {
        if (raw == null || raw.isBlank()) {
            return Set.of();
        }
        return Arrays.stream(raw.split(","))
                .map(String::trim)
                .filter(text -> !text.isBlank())
                .collect(Collectors.toCollection(java.util.LinkedHashSet::new));
    }

    private void info(String message) {
        JOptionPane.showMessageDialog(this, message, "DLUXE Manager", JOptionPane.INFORMATION_MESSAGE);
    }

    private boolean confirm(String message) {
        return JOptionPane.showConfirmDialog(this, message, "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    private JButton primaryButton(String text, java.util.function.Consumer<ActionEvent> action) {
        var button = new JButton(text);
        button.addActionListener(action::accept);
        button.setFocusPainted(false);
        return button;
    }

    private JButton sidebarButton(String text, Section section) {
        return sidebarButton(text, e -> showSection(section));
    }

    private JButton sidebarButton(String text, java.util.function.Consumer<ActionEvent> action) {
        var button = new JButton(text);
        button.addActionListener(action::accept);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(0x1F2937));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        return button;
    }

    private JTable table(DefaultTableModel model) {
        var table = new JTable(model);
        table.setRowHeight(28);
        table.setShowGrid(false);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);
        table.setRowSorter(new TableRowSorter<>(model));
        return table;
    }

    private static DefaultTableModel tableModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private static JPanel roundedPanel(java.awt.LayoutManager layout) {
        return new JPanel(layout) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                var graphics = (Graphics2D) g.create();
                graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                graphics.setColor(getBackground());
                graphics.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
                graphics.dispose();
            }
        };
    }

    private static JTextArea textArea() {
        var area = new JTextArea();
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(new EmptyBorder(8, 8, 8, 8));
        return area;
    }

    private static JLabel metricValueLabel() {
        var label = new JLabel("0");
        label.setFont(label.getFont().deriveFont(Font.BOLD, 32f));
        return label;
    }

    private enum Section {
        DASHBOARD("Dashboard"),
        CLIENTES("Clientes"),
        VEHICULOS("Vehiculos"),
        SERVICIOS("Servicios"),
        COTIZACIONES("Cotizaciones"),
        ORDENES("Ordenes");

        private final String label;

        Section(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }
}
