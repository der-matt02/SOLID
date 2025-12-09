package org.example.srp;

/**
 * Clase responsable únicamente de enviar notificaciones a los usuarios.
 * Cumple con SRP: tiene una única razón para cambiar (cambios en el sistema de notificaciones).
 */
public class NotificationService {
    
    /**
     * Envía un correo de bienvenida al usuario.
     * @param email El email del usuario al que se enviará la notificación
     */
    public void sendWelcomeEmail(String email) {
        System.out.println("Sending welcome email to " + email);
    }
}

