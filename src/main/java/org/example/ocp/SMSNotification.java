package org.example.ocp;

/**
 * Implementación de notificación por SMS.
 * Cumple con OCP: nueva funcionalidad agregada sin modificar código existente.
 */
public class SMSNotification implements Notification {
    
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

