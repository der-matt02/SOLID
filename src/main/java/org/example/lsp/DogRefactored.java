package org.example.lsp;

/**
 * Clase que representa un perro (versión refactorizada).
 * 
 * Los perros pueden caminar y hacer sonidos.
 * Implementa Walkable porque los perros pueden caminar.
 * 
 * Cumple con LSP: puede ser sustituido por AnimalRefactored sin problemas.
 */
public class DogRefactored extends AnimalRefactored implements Walkable {
    
    @Override
    public void makeSound() {
        System.out.println("Dog barks.");
    }
    
    @Override
    public void display() {
        System.out.println("This is a dog.");
    }
    
    @Override
    public void walk() {
        System.out.println("Dog is walking.");
    }
}

