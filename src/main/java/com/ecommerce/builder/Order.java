package com.ecommerce.builder;

import java.util.ArrayList;
import java.util.List;

/**
 * Patrón Builder
 * 
 * Uso en la vida real: Cuando tenemos objetos complejos de construir o cuando
 * hay
 * muchos parámetros opcionales en el constructor. En lugar de tener un
 * constructor
 * masivo con valores nulos (telescoping constructor antipattern), usamos
 * Builder .
 * Aquí, construir una Orden (Order) puede requerir múltiples productos,
 * direcciones
 * y opciones antes de ser finalizada.
 */
public class Order {
    private final String orderId;
    private final String customerName;
    private final String shippingAddress;
    private final String billingAddress;
    private final List<String> items;
    private final double baseTotal;
    private final boolean isGift;
    private final String giftMessage;

    // Constructor privado para obligar a usar el Builder
    private Order(OrderBuilder builder) {
        this.orderId = builder.orderId;
        this.customerName = builder.customerName;
        this.shippingAddress = builder.shippingAddress;
        this.billingAddress = builder.billingAddress;
        this.items = builder.items;
        this.baseTotal = builder.baseTotal;
        this.isGift = builder.isGift;
        this.giftMessage = builder.giftMessage;
    }

    public double getBaseTotal() {
        return baseTotal;
    }

    public String getOrderId() {
        return orderId;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", customerName='" + customerName + '\'' +
                ", shippingAddress='" + shippingAddress + '\'' +
                ", billingAddress='" + billingAddress + '\'' +
                ", items=" + items +
                ", baseTotal=$" + baseTotal +
                ", isGift=" + isGift +
                (isGift ? ", giftMessage='" + giftMessage + '\'' : "") +
                '}';
    }

    /**
     * Clase Builder estática anidada.
     */
    public static class OrderBuilder {
        // Atributos obligatorios
        private final String orderId;
        private final String customerName;

        // Atributos opcionales inicializados a valores por defecto
        private String shippingAddress = "Unknown";
        private String billingAddress = "Unknown";
        private List<String> items = new ArrayList<>();
        private double baseTotal = 0.0;
        private boolean isGift = false;
        private String giftMessage = "";

        public OrderBuilder(String orderId, String customerName) {
            this.orderId = orderId;
            this.customerName = customerName;
        }

        public OrderBuilder shippingAddress(String address) {
            this.shippingAddress = address;
            return this;
        }

        public OrderBuilder billingAddress(String address) {
            this.billingAddress = address;
            return this;
        }

        public OrderBuilder addItem(String item, double price) {
            this.items.add(item);
            this.baseTotal += price;
            return this;
        }

        public OrderBuilder asGift(String message) {
            this.isGift = true;
            this.giftMessage = message;
            return this;
        }

        // Método final para construir el objeto Inmutable
        public Order build() {
            if (this.items.isEmpty()) {
                throw new IllegalStateException("Cannot build an order without items.");
            }
            return new Order(this);
        }
    }
}
