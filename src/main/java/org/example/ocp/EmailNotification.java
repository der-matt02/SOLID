package org.example.ocp;

/**
 * Implementación de notificación por correo electrónico.
 * Cumple con OCP: nueva funcionalidad agregada sin modificar código existente.
 */
public class EmailNotification implements Notification {
    
    @Override
    public void send(String message) {
        System.out.println("Sending Email: " + message);
    }
}

