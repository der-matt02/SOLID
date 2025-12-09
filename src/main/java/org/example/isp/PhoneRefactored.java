package org.example.isp;

/**
 * Clase que representa un teléfono (versión refactorizada).
 * 
 * Los teléfonos pueden encenderse, apagarse y cargarse.
 * Implementa tanto Turnable como Chargeable porque los teléfonos
 * tienen todas estas capacidades.
 * 
 * Cumple con ISP: solo implementa las interfaces que realmente necesita.
 */
public class PhoneRefactored implements Turnable, Chargeable {
    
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

