package com.ecommerce.strategy;

/**
 * Estrategia Concreta 1
 * 
 * No aplica ningún descuento (útil para evitar NullPointerExceptions).
 */
public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public double applyDiscount(double total) {
        return total;
    }
}
