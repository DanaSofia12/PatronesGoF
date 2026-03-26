package com.ecommerce.strategy;

/**
 * Patrón Strategy - Estrategia Concreta 2
 * 
 * Uso en la vida real: Promociones y reglas de negocio dinámicas. 
 * En lugar de usar múltiples if-else anidados para calcular el total
 * dependiendo del período (BlackFriday, Navidad), configuramos la 
 * estrategia de descuento en tiempo de ejecución.
 */
public class PercentageDiscountStrategy implements DiscountStrategy {
    private final double percentage;

    public PercentageDiscountStrategy(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double total) {
        double discountAmount = total * (percentage / 100);
        System.out.println("==> [Strategy] Applied discount of " + percentage + "%. Saved: $" + discountAmount);
        return total - discountAmount;
    }
}
