package com.ecommerce.decorator;

import com.ecommerce.builder.Order;

/**
 * Patrón Decorator - Clase Decoradora Base
 * 
 * Mantiene una referencia al componente envuelto (OrderProcessing).
 */
public abstract class OrderDecorator implements OrderProcessing {
    protected OrderProcessing wrappedProcessing;

    public OrderDecorator(OrderProcessing wrappedProcessing) {
        this.wrappedProcessing = wrappedProcessing;
    }

    @Override
    public double process(Order order, double currentTotal) {
        // Delega la ejecución inicial al componente envuelto
        return wrappedProcessing.process(order, currentTotal);
    }
}
