package org.example.ocp;

/**
 * Implementación de notificación por Fax.
 * 
 * Este es un ejemplo de cómo el principio OCP permite agregar nuevas funcionalidades
 * sin modificar el código existente. Simplemente implementamos la interfaz Notification
 * y podemos usarla inmediatamente con NotificationServiceOCP.
 * 
 * Cumple con OCP: nueva funcionalidad agregada sin modificar código existente.
 */
public class FaxNotification implements Notification {
    
    @Override
    public void send(String message) {
        System.out.println("Sending Fax: " + message);
    }
}

