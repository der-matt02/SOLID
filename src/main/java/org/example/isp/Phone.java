package org.example.isp;

/**
 * Clase que representa un teléfono.
 * 
 * Los teléfonos pueden encenderse, apagarse y cargarse.
 * Esta clase funciona correctamente con la interfaz Device.
 */
public class Phone implements Device {
    
    @Override
    public void turnOn() {
        System.out.println("Phone is turning on.");
    }
    
    @Override
    public void turnOff() {
        System.out.println("Phone is turning off.");
    }
    
    @Override
    public void charge() {
        System.out.println("Phone is charging.");
    }
}

