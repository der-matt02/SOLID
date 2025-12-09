package org.example.dip;

/**
 * Interfaz que define el contrato para métodos de pago.
 * 
 * Esta es la abstracción de alto nivel que cumple con DIP.
 * Las clases de alto nivel deben depender de esta abstracción,
 * no de las implementaciones concretas.
 * 
 * Cumple con DIP: Define el comportamiento esperado sin depender
 * de detalles de implementación.
 */
public interface PaymentMethod {
    /**
     * Procesa un pago con el método de pago específico.
     * @param amount La cantidad a pagar
     */
    void processPayment(double amount);
}

