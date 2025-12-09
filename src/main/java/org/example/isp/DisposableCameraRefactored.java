package org.example.isp;

/**
 * Clase que representa una cámara desechable (versión refactorizada).
 * 
 * Las cámaras desechables pueden encenderse y apagarse, pero NO pueden recargarse.
 * Solo implementa Turnable porque esa es la única funcionalidad que necesita.
 * NO implementa Chargeable porque las cámaras desechables no se recargan.
 * 
 * Cumple con ISP: solo implementa la interfaz que realmente necesita.
 * No hay necesidad de lanzar excepciones porque no implementa métodos innecesarios.
 */
public class DisposableCameraRefactored implements Turnable {
    
    @Override
    public void turnOn() {
        System.out.println("Disposable camera is turning on.");
    }
    
    @Override
    public void turnOff() {
        System.out.println("Disposable camera is turning off.");
    }
    
    // NO implementa charge() porque las cámaras desechables no pueden recargarse
    // Esto es correcto: no viola ningún contrato
}

