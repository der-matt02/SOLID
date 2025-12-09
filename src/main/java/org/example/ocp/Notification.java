package org.example.ocp;

/**
 * Interfaz que define el contrato para todos los tipos de notificaciones.
 * Cumple con OCP: permite extender nuevos tipos de notificación sin modificar código existente.
 */
public interface Notification {
    /**
     * Envía una notificación con el mensaje especificado.
     * @param message El mensaje a enviar
     */
    void send(String message);
}

