package org.example.dip;

/**
 * Implementación concreta de pago con criptomonedas.
 * 
 * Esta es una implementación de bajo nivel que depende de la abstracción PaymentMethod.
 * Cumple con DIP: Los detalles (implementación) dependen de la abstracción.
 * 
 * Esta clase puede agregarse sin modificar PaymentProcessorRefactored,
 * demostrando la flexibilidad del diseño basado en DIP.
 */
public class CryptoPayment implements PaymentMethod {
    
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing cryptocurrency payment of $" + amount);
    }
}

