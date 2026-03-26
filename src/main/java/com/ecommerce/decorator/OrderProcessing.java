package com.ecommerce.decorator;

import com.ecommerce.builder.Order;

/**
 * Patrón Decorator - Componente base (Interfaz)
 */
public interface OrderProcessing {
    /**
     * Procesa la orden y devuelve el costo total (incluyendo extras).
     */
    double process(Order order, double currentTotal);
}
