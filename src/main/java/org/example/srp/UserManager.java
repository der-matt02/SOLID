package org.example.srp;

/**
 * Clase responsable únicamente de orquestar el flujo de agregar usuarios.
 * Cumple con SRP: tiene una única razón para cambiar (cambios en el flujo de negocio).
 * Delega las responsabilidades específicas a las clases correspondientes.
 */
public class UserManager {
    private UserValidator validator;
    private UserRepository repository;
    private NotificationService notificationService;
    
    /**
     * Constructor que inicializa las dependencias.
     * @param validator Validador de usuarios
     * @param repository Repositorio para persistencia
     * @param notificationService Servicio de notificaciones
     */
    public UserManager(UserValidator validator, UserRepository repository, NotificationService notificationService) {
        this.validator = validator;
        this.repository = repository;
        this.notificationService = notificationService;
    }
    
    /**
     * Agrega un usuario al sistema.
     * Orquesta el flujo: validación -> persistencia -> notificación
     * @param email El email del usuario
     * @param password La contraseña del usuario
     */
    public void addUser(String email, String password) {
        if (validator.validate(email, password)) {
            repository.save(email, password);
            notificationService.sendWelcomeEmail(email);
        } else {
            System.out.println("Invalid email or password. User not added.");
        }
    }
}

