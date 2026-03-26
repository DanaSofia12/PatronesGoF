package com.ecommerce.decorator;

import com.ecommerce.builder.Order;

/**
 * Patrón Decorator - Decorador Concreto
 * 
 * Añade envío exprés a la orden.
 */
public class ExpressShippingDecorator extends OrderDecorator {
    private static final double EXPRESS_FEE = 15.0;

    public ExpressShippingDecorator(OrderProcessing wrappedProcessing) {
        super(wrappedProcessing);
    }

    @Override
    public double process(Order order, double currentTotal) {
        double total = super.process(order, currentTotal);
        System.out.println("==> [Decorator Added] Adding Express Shipping. Extra fee: $" + EXPRESS_FEE);
        return total + EXPRESS_FEE;
    }
}
