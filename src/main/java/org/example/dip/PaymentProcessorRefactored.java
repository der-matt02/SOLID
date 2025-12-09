package org.example.dip;

/**
 * Clase de alto nivel que procesa pagos (versión refactorizada).
 * 
 * SOLUCIÓN DIP: Esta clase ahora depende de la abstracción PaymentMethod
 * en lugar de depender de una implementación concreta.
 * 
 * Ventajas:
 * - Puede trabajar con cualquier implementación de PaymentMethod
 * - No necesita modificarse cuando se agregan nuevos métodos de pago
 * - Es fácil de probar (se puede inyectar un mock)
 * - El sistema es flexible y extensible
 */
public class PaymentProcessorRefactored {
    private final PaymentMethod paymentMethod;
    
    /**
     * Constructor que recibe la abstracción como dependencia.
     * 
     * CUMPLE CON DIP: Depende de la abstracción, no de la implementación concreta.
     * Esto permite la inyección de dependencias.
     * 
     * @param paymentMethod La implementación de PaymentMethod a usar
     */
    public PaymentProcessorRefactored(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    /**
     * Realiza un pago usando el método de pago inyectado.
     * @param amount La cantidad a pagar
     */
    public void makePayment(double amount) {
        paymentMethod.processPayment(amount);
    }
}

