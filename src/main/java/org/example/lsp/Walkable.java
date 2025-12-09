package org.example.lsp;

/**
 * Interfaz que define el contrato para animales que pueden caminar.
 * 
 * Esta interfaz separa la funcionalidad de caminar de la clase base Animal,
 * permitiendo que solo los animales que realmente pueden caminar implementen esta interfaz.
 * 
 * Esto cumple con LSP: solo los animales que pueden caminar implementan esta interfaz.
 */
public interface Walkable {
    /**
     * Hace que el animal camine.
     */
    void walk();
}

