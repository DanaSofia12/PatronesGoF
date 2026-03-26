package com.ecommerce.command;

import com.ecommerce.builder.Order;
import com.ecommerce.facade.OrderProcessingFacade;

/**
 * Patrón Command - Comando Concreto
 * 
 * Encapsular una solicitud como un objeto. Permite parametrizar
 * clientes con distintas peticiones, encolar o registrar peticiones (como un historial),
 * y soportar operaciones que se pueden deshacer (undo/redo).
 * Se encapsula la acción de "Realizar una Orden" hacia el sistema principal (Facade).
 */
public class PlaceOrderCommand implements Command {
    private final OrderProcessingFacade system;
    private final Order order;
    private final String paymentType;
    private final String discountType;

    public PlaceOrderCommand(OrderProcessingFacade system, Order order, String paymentType, String discountType) {
        this.system = system;
        this.order = order;
        this.paymentType = paymentType;
        this.discountType = discountType;
    }

    @Override
    public void execute() {
        System.out.println("==> [Ejecución comando] Ejecutando para la orden " + order.getOrderId());
        system.placeOrder(order, paymentType, discountType);
    }
}
