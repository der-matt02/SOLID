package org.example.ocp;

/**
 * Implementación de notificación push.
 * Cumple con OCP: nueva funcionalidad agregada sin modificar código existente.
 */
public class PushNotification implements Notification {
    
    @Override
    public void send(String message) {
        System.out.println("Sending Push Notification: " + message);
    }
}

