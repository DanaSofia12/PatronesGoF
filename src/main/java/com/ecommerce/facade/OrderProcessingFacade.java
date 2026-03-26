package com.ecommerce.facade;

import com.ecommerce.builder.Order;
import com.ecommerce.decorator.*;
import com.ecommerce.factory.PaymentProcessor;
import com.ecommerce.factory.PaymentProcessorFactory;
import com.ecommerce.singleton.ConfigurationManager;
import com.ecommerce.strategy.DiscountStrategy;
import com.ecommerce.strategy.NoDiscountStrategy;
import com.ecommerce.strategy.PercentageDiscountStrategy;

/**
 * Patrón Facade - Facade
 * 
 * Uso en la vida real: Ocultar la complejidad de los subsistemas y proveer una 
 * interfaz simple al cliente. Procesar una orden implica verificar stock, calcular
 * descuentos, añadir extras (envolturas, envío), y procesar el pago. 
 * El Facade coordina todas estas clases (Builder, Strategy, Decorator, Factory).
 */
public class OrderProcessingFacade {
    private final InventorySystem inventorySystem;

    public OrderProcessingFacade() {
        this.inventorySystem = new InventorySystem();
    }

    /**
     *  "Hacer Pedido"
     */
    public void placeOrder(Order order, String paymentType, String discountType) {
        System.out.println("\n---Empezando procesamiento de la orden " + order.getOrderId() + " ---");

        // Obtener configuración
        ConfigurationManager config = ConfigurationManager.getInstance();
        boolean discountEnabled = Boolean.parseBoolean(config.getProperty("discount.enabled"));

        // Verificar Inventario
        if (!inventorySystem.checkStock(order)) {
            System.out.println("Proceso fallido: Fuerda de stock.");
            return;
        }

        // Aplicar Estrategia de Descuento
        DiscountStrategy discountStrategy;
        if (discountEnabled && "BLACK_FRIDAY".equals(discountType)) {
            discountStrategy = new PercentageDiscountStrategy(20.0);
        } else {
            discountStrategy = new NoDiscountStrategy();
        }
        
        double currentTotal = discountStrategy.applyDiscount(order.getBaseTotal());

        // Calcular costo final con extras
        OrderProcessing processing = new BasicOrderProcessing();
        
        //  Si es un regalo, decoramos
        if (order.toString().contains("TieneRegalo=true")) {
            processing = new GiftWrapDecorator(processing);
        }
        //  Añadimos siempre Envío Exprés para simplificar
        processing = new ExpressShippingDecorator(processing);
        
        double finalTotal = processing.process(order, currentTotal);
        System.out.println("==> [Facade] Total final calculado: $" + finalTotal);

        // 5. Procesar Pago (Factory Method)
        PaymentProcessor paymentProcessor = PaymentProcessorFactory.createProcessor(paymentType);
        boolean paymentSuccess = paymentProcessor.processPayment(finalTotal);

        if (paymentSuccess) {
            // Actualizar inventario final
            inventorySystem.updateStock(order);
            System.out.println("--- Orden procesada correctamente ---\n");
        } else {
            System.out.println("--- Falló el procesamiento (Payment Error) ---\n");
        }
    }
}
