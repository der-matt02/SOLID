package org.example.lsp;

/**
 * Clase que representa un pez (versión refactorizada).
 * 
 * Los peces pueden hacer sonidos pero NO pueden caminar.
 * NO implementa Walkable porque los peces no caminan.
 * 
 * Cumple con LSP: puede ser sustituido por AnimalRefactored sin problemas.
 * No hay necesidad de lanzar excepciones porque no implementa Walkable.
 */
public class FishRefactored extends AnimalRefactored {
    
    @Override
    public void makeSound() {
        System.out.println("Fish makes bubble sounds.");
    }
    
    @Override
    public void display() {
        System.out.println("This is a fish.");
    }
    
    // NO implementa walk() porque los peces no caminan
    // Esto es correcto: no viola ningún contrato
}

