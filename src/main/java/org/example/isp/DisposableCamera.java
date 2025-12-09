package org.example.isp;

/**
 * Clase que representa una cámara desechable.
 * 
 * PROBLEMA: Esta clase viola el principio ISP porque está obligada
 * a implementar el método charge() de la interfaz Device, aunque
 * las cámaras desechables no pueden ser recargadas.
 * 
 * Esto causa que se lance una excepción cuando se intenta cargar
 * una cámara desechable, rompiendo el contrato de la interfaz.
 */
public class DisposableCamera implements Device {
    
    @Override
    public void turnOn() {
        System.out.println("Disposable camera is turning on.");
    }
    
    @Override
    public void turnOff() {
        System.out.println("Disposable camera is turning off.");
    }
    
    @Override
    public void charge() {
        // VIOLACIÓN DE ISP: Las cámaras desechables no pueden cargarse
        // pero estamos obligados a implementar este método
        throw new UnsupportedOperationException("Disposable cameras cannot be charged.");
    }
}

