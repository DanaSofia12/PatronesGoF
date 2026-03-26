package com.ecommerce.command;

/**
 * Patrón Command - Interfaz Command
 */
public interface Command {
    void execute();
    // En escenarios reales a menudo también incluyen métodos como undo() o rollback()
}
