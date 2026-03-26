package com.ecommerce.factory;

/**
 * Producto Básico - Factory Method
 */
public interface PaymentProcessor {
    /**
     * Procesa el pago de una cantidad específica
     */
    boolean processPayment(double amount);
}
