package com.ecommerce;

import com.ecommerce.app.EcommerceApp;

/**
 * Cliente - Punto de entrada de la aplicación.
 */
public class Main {
    public static void main(String[] args) {
        // Inicializa y arranca la aplicación interactiva
        EcommerceApp app = new EcommerceApp();
        app.start();
    }
}
