package org.example.dip;

/**
 * Clase de alto nivel que procesa pagos.
 * 
 * PROBLEMA: Esta clase viola el principio DIP porque depende directamente
 * de una implementación concreta (CreditCardPayment) en lugar de depender
 * de una abstracción.
 * 
 * Esto hace que:
 * - No se puedan agregar nuevos métodos de pago sin modificar esta clase
 * - Sea difícil realizar pruebas unitarias (no se puede hacer mock)
 * - El sistema sea rígido y difícil de extender
 */
public class PaymentProcessor {
    private CreditCardPayment payment;
    
    /**
     * Constructor que crea una dependencia directa con CreditCardPayment.
     * 
     * VIOLACIÓN DE DIP: Dependencia directa de una clase concreta.
     */
    public PaymentProcessor() {
        this.payment = new CreditCardPayment(); // Dependencia directa
    }
    
    /**
     * Realiza un pago.
     * @param amount La cantidad a pagar
     */
    public void makePayment(double amount) {
        payment.processPayment(amount);
    }
}

