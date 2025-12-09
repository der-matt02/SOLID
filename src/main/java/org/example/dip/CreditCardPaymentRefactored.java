package org.example.dip;

/**
 * Implementación concreta de pago con tarjeta de crédito (versión refactorizada).
 * 
 * Esta es una implementación de bajo nivel que depende de la abstracción PaymentMethod.
 * Cumple con DIP: Los detalles (implementación) dependen de la abstracción.
 */
public class CreditCardPaymentRefactored implements PaymentMethod {
    
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
    }
}

