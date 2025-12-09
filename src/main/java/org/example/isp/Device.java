package org.example.isp;

/**
 * Interfaz que representa un dispositivo electrónico.
 * 
 * PROBLEMA: Esta interfaz viola el principio ISP porque incluye métodos
 * que no son aplicables a todos los dispositivos. Por ejemplo, no todos
 * los dispositivos pueden ser recargados (como las cámaras desechables).
 * 
 * Esto fuerza a las clases que implementan esta interfaz a implementar
 * métodos que no necesitan, lo que puede llevar a lanzar excepciones.
 */
public interface Device {
    /**
     * Enciende el dispositivo.
     */
    void turnOn();
    
    /**
     * Apaga el dispositivo.
     */
    void turnOff();
    
    /**
     * Carga el dispositivo.
     * 
     * PROBLEMA: No todos los dispositivos pueden ser recargados.
     * Esto viola ISP porque fuerza a implementar un método innecesario.
     */
    void charge();
}

