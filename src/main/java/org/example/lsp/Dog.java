package org.example.lsp;

/**
 * Clase que representa un perro.
 * Los perros pueden caminar y hacer sonidos.
 */
public class Dog extends Animal {
    
    @Override
    public void makeSound() {
        System.out.println("Dog barks.");
    }
    
    @Override
    public void walk() {
        System.out.println("Dog is walking.");
    }
}

