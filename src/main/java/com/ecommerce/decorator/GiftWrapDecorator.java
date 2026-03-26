package com.ecommerce.decorator;

import com.ecommerce.builder.Order;

/**
 * Patrón Decorator - Decorador Concreto
 * 
 * Uso en la vida real: Añadir responsabilidades o funcionalidades a un objeto 
 * de manera dinámica. Aquí añadimos Envoltura de Regalo, lo cual aumenta el 
 * costo total y añade un paso extra al proceso de la orden, sin modificar la 
 * clase original de procesamiento de órdenes (Principio Open/Closed).
 */
public class GiftWrapDecorator extends OrderDecorator {
    private static final double GIFT_WRAP_FEE = 5.0;

    public GiftWrapDecorator(OrderProcessing wrappedProcessing) {
        super(wrappedProcessing);
    }

    @Override
    public double process(Order order, double currentTotal) {
        // Ejecutar procesamiento base primero
        double total = super.process(order, currentTotal);
        
        // Añadir lógica propia del decorador
        System.out.println("==> [Decorator Added] Adding Gift Wrap. Extra fee: $" + GIFT_WRAP_FEE);
        return total + GIFT_WRAP_FEE;
    }
}
