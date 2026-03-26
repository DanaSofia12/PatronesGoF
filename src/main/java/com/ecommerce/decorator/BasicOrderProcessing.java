package com.ecommerce.decorator;

import com.ecommerce.builder.Order;

/**
 * Patrón Decorator - Componente Concreto
 * 
 * Implementación base del procesamiento de una orden.
 */
public class BasicOrderProcessing implements OrderProcessing {
    @Override
    public double process(Order order, double currentTotal) {
        System.out.println("==> [Decorator Component] Basic order processing for " + order.getOrderId());
        return currentTotal; // No altera el total, solo devuelve la base
    }
}
