package com.ecommerce.factory;

/**
 * Producto Concreto - Factory Method
 * 
 * Simula el procesamiento de un pago por tarjeta de crédito.
 */
public class CreditCardProcessor implements PaymentProcessor {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("==> [Factory Method] Processing credit card payment of $" + amount);
        // Lógica de conexión con pasarela bancaria o Stripe...
        return true;
    }
}
