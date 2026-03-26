package com.ecommerce.singleton;

import java.util.Properties;

/**
 * Patrón Singleton
 * 
 * Uso en la vida real: Managing configuration settings globally without 
 * having to pass around a configuration object or reading from a file multiple times.
 * En un entorno profesional, esto asegura que solo hay una instancia que controla 
 * el acceso a un recurso compartido (como la base de datos o propiedades del sistema).
 */
public class ConfigurationManager {
    
    // Instancia estática volátil para asegurar visibilidad en un entorno multihilo
    private static volatile ConfigurationManager instance;
    private Properties config;

    // El constructor privado previene la instanciación directa
    private ConfigurationManager() {
        config = new Properties();
        // Simulando la carga de configuración desde un archivo o base de datos
        System.out.println("==> [Singleton] Loading configuration from properties...");
        config.setProperty("db.url", "jdbc:mysql://localhost:3306/ecommerce");
        config.setProperty("store.name", "Java Design Patterns Store");
        config.setProperty("discount.enabled", "true");
    }

    /**
     * Método estático para obtener la única instancia mediante Double-Checked Locking.
     */
    public static ConfigurationManager getInstance() {
        if (instance == null) {
            synchronized (ConfigurationManager.class) {
                if (instance == null) {
                    instance = new ConfigurationManager();
                }
            }
        }
        return instance;
    }

    // Métodos de negocio de la clase
    public String getProperty(String key) {
        return config.getProperty(key);
    }
    
    public void setProperty(String key, String value) {
        config.setProperty(key, value);
    }
}
