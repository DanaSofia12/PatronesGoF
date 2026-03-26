package com.ecommerce.strategy;

/**
 * Patrón Strategy - Interfaz
 * 
 * Encapsula la familia de algoritmos (descuentos) y los hace intercambiables.
 */
public interface DiscountStrategy {
    /**
     * Aplica el algoritmo de descuento sobre el total base de una orden.
     * @param total Monto inicial.
     * @return Monto después del descuento calculado.
     */
    double applyDiscount(double total);
}
