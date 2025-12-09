package org.example.dip;

/**
 * Clase concreta que representa un método de pago con tarjeta de crédito.
 * 
 * Esta clase es una implementación concreta de bajo nivel.
 * En el código inicial, PaymentProcessor depende directamente de esta clase,
 * lo que viola el principio DIP.
 */
public class CreditCardPayment {
    
    /**
     * Procesa un pago con tarjeta de crédito.
     * @param amount La cantidad a pagar
     */
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
    }
}
