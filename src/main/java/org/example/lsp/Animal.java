package org.example.lsp;

/**
 * Clase base para animales.
 * 
 * NOTA: Esta implementación inicial viola el principio LSP porque
 * no todos los animales pueden caminar (por ejemplo, los peces).
 */
public abstract class Animal {
    
    /**
     * Hace que el animal emita un sonido.
     */
    public abstract void makeSound();
    
    /**
     * Hace que el animal camine.
     * 
     * PROBLEMA: No todos los animales pueden caminar.
     * Esto viola LSP cuando una subclase (como Fish) no puede implementar este método.
     */
    public abstract void walk();
}

