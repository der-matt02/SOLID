package org.example.srp;

/**
 * Clase responsable únicamente de la persistencia de usuarios.
 * Cumple con SRP: tiene una única razón para cambiar (cambios en el almacenamiento de datos).
 */
public class UserRepository {
    
    /**
     * Guarda un usuario en la base de datos.
     * @param email El email del usuario
     * @param password La contraseña del usuario
     */
    public void save(String email, String password) {
        System.out.println("Saving user to the database...");
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }
}

