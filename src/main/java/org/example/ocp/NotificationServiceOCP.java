package org.example.ocp;

/**
 * Servicio de notificaciones refactorizado para cumplir con el principio OCP.
 * 
 * ANTES (Violación de OCP):
 * - Usaba condicionales if/else para cada tipo de notificación
 * - Requería modificar esta clase cada vez que se agregaba un nuevo tipo
 * 
 * DESPUÉS (Cumple OCP):
 * - Usa polimorfismo a través de la interfaz Notification
 * - Puede extenderse agregando nuevas implementaciones sin modificar esta clase
 * - Abierta para extensión, cerrada para modificación
 */
public class NotificationServiceOCP {
    
    /**
     * Envía una notificación usando el método de notificación especificado.
     * Este método no necesita modificarse cuando se agregan nuevos tipos de notificación.
     * 
     * @param notification La implementación de Notification a usar
     * @param message El mensaje a enviar
     */
    public void sendNotification(Notification notification, String message) {
        notification.send(message);
    }
}

