package org.example.srp;

import java.util.regex.Pattern;

/**
 * Clase responsable únicamente de validar usuarios.
 * Cumple con SRP: tiene una única razón para cambiar (cambios en las reglas de validación).
 */
public class UserValidator {
    
    /**
     * Valida si un email tiene un formato válido.
     * @param email El email a validar
     * @return true si el email es válido, false en caso contrario
     */
    public boolean isValidEmail(String email) {
        return Pattern.matches("^[A-Za-z0-9+_.-]+@(.+)$", email);
    }
    
    /**
     * Valida si una contraseña cumple con los requisitos mínimos.
     * @param password La contraseña a validar
     * @return true si la contraseña es válida, false en caso contrario
     */
    public boolean isValidPassword(String password) {
        return password.length() >= 8;
    }
    
    /**
     * Valida tanto el email como la contraseña.
     * @param email El email a validar
     * @param password La contraseña a validar
     * @return true si ambos son válidos, false en caso contrario
     */
    public boolean validate(String email, String password) {
        return isValidEmail(email) && isValidPassword(password);
    }
}

