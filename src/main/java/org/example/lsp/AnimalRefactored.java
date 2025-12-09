package org.example.lsp;

/**
 * Clase base refactorizada para animales.
 * 
 * SOLUCIÓN LSP: Separamos las responsabilidades.
 * - Todos los animales pueden hacer sonidos (método abstracto en la clase base)
 * - Solo algunos animales pueden caminar (interfaz Walkable)
 * 
 * Esto cumple con LSP porque todas las subclases pueden ser sustituidas
 * por Animal sin romper el comportamiento esperado.
 */
public abstract class AnimalRefactored {
    
    /**
     * Hace que el animal emita un sonido.
     * Todos los animales pueden hacer sonidos.
     */
    public abstract void makeSound();
    
    /**
     * Muestra información sobre el animal.
     */
    public abstract void display();
}

