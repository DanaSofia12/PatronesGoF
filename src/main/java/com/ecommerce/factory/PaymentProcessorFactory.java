package com.ecommerce.factory;

/**
 * Patrón Factory Method (y Simple Factory)
 * 
 * Uso en la vida real: Delegar la instanciación de objetos complejos o dependientes
 * a una clase de Fábrica. Sirve para desacoplar el cliente (quien solicita el pago) 
 * de la clase concreta (CreditCard, PayPal, etc). Si mañana añadimos CryptoProcessor,
 * solo cambiamos la factoría, no el código del cliente.
 */
public class PaymentProcessorFactory {
    
    // Método de fabricación (Factory Method)
    public static PaymentProcessor createProcessor(String type) {
        if ("CREDIT_CARD".equalsIgnoreCase(type)) {
            return new CreditCardProcessor();
        } else if ("PAYPAL".equalsIgnoreCase(type)) {
            return new PayPalProcessor();
        }
        throw new IllegalArgumentException("Unknown payment method: " + type);
    }
}
