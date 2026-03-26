package com.ecommerce.command;

import java.util.ArrayList;
import java.util.List;

/**
 * Patrón Command - Invoker
 * 
 * Responsable de solicitar la ejecución de los comandos.
 * En un sistema profesional, esto podría ser un Message Broker o Job Queue 
 * que encola peticiones y las ejecuta de forma asíncrona.
 */
public class CommandInvoker {
    private final List<Command> commandHistory = new ArrayList<>();

    public void executeCommand(Command command) {
        command.execute();
        commandHistory.add(command); // Guardar log o historial
    }

    public int getHistorySize() {
        return commandHistory.size();
    }
}
