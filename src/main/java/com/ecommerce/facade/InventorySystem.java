package com.ecommerce.facade;

import com.ecommerce.builder.Order;

/**
 * Subsistema complejo 1 - Inventario
 */
public class InventorySystem {
    public boolean checkStock(Order order) {
        System.out.println("==> [Subsystem] Checking inventory for order " + order.getOrderId());
        // Simulación: Siempre hay stock
        return true;
    }
    
    public void updateStock(Order order) {
        System.out.println("==> [Subsystem] Updating inventory after order " + order.getOrderId());
    }
}
