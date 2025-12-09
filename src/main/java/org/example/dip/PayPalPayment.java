package org.example.dip;

/**
 * Implementación concreta de pago con PayPal.
 * 
 * Esta es una implementación de bajo nivel que depende de la abstracción PaymentMethod.
 * Cumple con DIP: Los detalles (implementación) dependen de la abstracción.
 * 
 * Esta clase puede agregarse sin modificar PaymentProcessorRefactored,
 * demostrando la flexibilidad del diseño basado en DIP.
 */
public class PayPalPayment implements PaymentMethod {
    
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
    }
}

