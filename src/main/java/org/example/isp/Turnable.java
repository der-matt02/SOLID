package org.example.isp;

/**
 * Interfaz que define el contrato para dispositivos que pueden encenderse y apagarse.
 * 
 * Esta interfaz segregada cumple con ISP: solo contiene métodos
 * que aplican a todos los dispositivos que pueden encenderse/apagarse.
 */
public interface Turnable {
    /**
     * Enciende el dispositivo.
     */
    void turnOn();
    
    /**
     * Apaga el dispositivo.
     */
    void turnOff();
}

