package com.ecommerce.factory;

/**
 * Producto Concreto - Factory Method
 * 
 * Simula el procesamiento de un pago por PayPal.
 */
public class PayPalProcessor implements PaymentProcessor {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("==> [Factory Method] Processing PayPal payment of $" + amount + " through secure API.");
        // Lógica de validación con API de PayPal...
        return true;
    }
}
