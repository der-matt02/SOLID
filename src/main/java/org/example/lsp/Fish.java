package org.example.lsp;

/**
 * Clase que representa un pez.
 * 
 * PROBLEMA: Esta clase viola el principio LSP porque
 * hereda el método walk() de Animal, pero los peces no pueden caminar.
 * Esto causa que se lance una excepción cuando se intenta hacer caminar a un pez.
 */
public class Fish extends Animal {
    
    @Override
    public void makeSound() {
        System.out.println("Fish makes bubble sounds.");
    }
    
    @Override
    public void walk() {
        // VIOLACIÓN DE LSP: Los peces no pueden caminar
        // Esto rompe el contrato de la clase base Animal
        throw new UnsupportedOperationException("Fish can't walk.");
    }
}

