package org.example.isp;

/**
 * Interfaz que define el contrato para dispositivos que pueden ser recargados.
 * 
 * Esta interfaz segregada cumple con ISP: solo contiene métodos
 * que aplican a dispositivos recargables. Los dispositivos que no
 * pueden recargarse simplemente no implementan esta interfaz.
 */
public interface Chargeable {
    /**
     * Carga el dispositivo.
     */
    void charge();
}

