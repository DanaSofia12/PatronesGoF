package com.ecommerce.app;

import com.ecommerce.builder.Order;
import com.ecommerce.command.CommandInvoker;
import com.ecommerce.command.PlaceOrderCommand;
import com.ecommerce.facade.OrderProcessingFacade;
import com.ecommerce.singleton.ConfigurationManager;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Maneja la interacción con el usuario y orquesta el uso de los patrones.
 */
public class EcommerceApp {

    private final OrderProcessingFacade systemFacade;
    private final CommandInvoker invoker;
    private final Map<String, Order> currentOrders;
    private final Scanner scanner;

    public EcommerceApp() {
        this.systemFacade = new OrderProcessingFacade();
        this.invoker = new CommandInvoker();
        this.currentOrders = new HashMap<>();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean exit = false;
        while (!exit) {
            printMenu();
            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    viewConfiguration();
                    break;
                case "2":
                    createOrder();
                    break;
                case "3":
                    viewOrders();
                    break;
                case "4":
                    processOrder();
                    break;
                case "5":
                    exit = true;
                    System.out.println("Saliendo de la aplicación...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n==========================================");
        System.out.println("                E-COMMERCE                  ");
        System.out.println("==========================================");
        System.out.println("1. Ver Configuración de la Tienda");
        System.out.println("2. Crear Nueva Orden");
        System.out.println("3. Ver Órdenes Creadas");
        System.out.println("4. Procesar una Orden ");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void viewConfiguration() {
        ConfigurationManager config = ConfigurationManager.getInstance();
        System.out.println("\n--- Configuración de la Tienda ---");
        System.out.println("Nombre: " + config.getProperty("store.name"));
        System.out.println("DB URL: " + config.getProperty("db.url"));
        System.out.println("Descuentos Activos: " + config.getProperty("discount.enabled"));
        System.out.println("----------------------------------");
    }

    private void createOrder() {
        System.out.println("\n--- Crear Nueva Orden ---");
        System.out.print("Ingrese ID de la orden (ej. ORD-1001): ");
        String orderId = scanner.nextLine();
        System.out.print("Ingrese el nombre del cliente: ");
        String customerName = scanner.nextLine();

        Order.OrderBuilder builder = new Order.OrderBuilder(orderId, customerName);

        System.out.print("Ingrese artículo a comprar (ej. Laptop): ");
        String item = scanner.nextLine();
        System.out.print("Ingrese precio del artículo: ");
        double price = Double.parseDouble(scanner.nextLine());
        builder.addItem(item, price);

        System.out.print("¿Es un regalo? (s/n): ");
        String isGift = scanner.nextLine();
        if ("s".equalsIgnoreCase(isGift)) {
            System.out.print("Ingrese un mensaje para el regalo: ");
            String msg = scanner.nextLine();
            builder.asGift(msg);
        }

        try {
            Order order = builder.build();
            currentOrders.put(orderId, order);
            System.out.println("Orden creada con éxito: \n" + order);
        } catch (Exception e) {
            System.out.println("Error al crear la orden: " + e.getMessage());
        }
    }

    private void viewOrders() {
        System.out.println("\n--- Órdenes Pendientes ---");
        if (currentOrders.isEmpty()) {
            System.out.println("No hay órdenes pendientes.");
        } else {
            currentOrders.values().forEach(System.out::println);
        }
        System.out.println("--------------------------");
    }

    private void processOrder() {
        System.out.println("\n--- Procesar Una Orden ---");
        if (currentOrders.isEmpty()) {
            System.out.println("Primero debe crear una orden (Opción 2).");
            return;
        }

        System.out.print("Ingrese el ID de la orden a procesar: ");
        String orderId = scanner.nextLine();

        Order order = currentOrders.get(orderId);
        if (order == null) {
            System.out.println("Orden no encontrada.");
            return;
        }

        System.out.println("Seleccione Método de Pago:");
        System.out.println("1. Tarjeta de Crédito (CREDIT_CARD)");
        System.out.println("2. PayPal (PAYPAL)");
        System.out.print("Opción: ");
        String paymentChoice = scanner.nextLine();
        String paymentType = "1".equals(paymentChoice) ? "CREDIT_CARD" : "PAYPAL";

        System.out.println("Seleccione Estrategia de Descuento:");
        System.out.println("1. Ninguno (NONE)");
        System.out.println("2. Black Friday 20% (BLACK_FRIDAY)");
        System.out.print("Opción: ");
        String discountChoice = scanner.nextLine();
        String discountType = "2".equals(discountChoice) ? "BLACK_FRIDAY" : "NONE";

        // Usamos Command para encapsular la ejecución y Facade para coordinar la lógica
        PlaceOrderCommand cmd = new PlaceOrderCommand(systemFacade, order, paymentType, discountType);
        
        System.out.println("\n>>> Ejecutando Comando...");
        invoker.executeCommand(cmd);

        // Removemos la orden de las pendientes ya que fue procesada
        currentOrders.remove(orderId);
        System.out.println("Comandos totales en el historial: " + invoker.getHistorySize());
    }
}
