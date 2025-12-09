package org.example;

import org.example.srp.UserManager;
import org.example.srp.UserRepository;
import org.example.srp.UserValidator;
import org.example.srp.NotificationService;
import org.example.ocp.Notification;
import org.example.ocp.NotificationServiceOCP;
import org.example.ocp.EmailNotification;
import org.example.ocp.SMSNotification;
import org.example.ocp.PushNotification;
import org.example.ocp.FaxNotification;
import org.example.lsp.Animal;
import org.example.lsp.Dog;
import org.example.lsp.Fish;
import org.example.lsp.AnimalRefactored;
import org.example.lsp.DogRefactored;
import org.example.lsp.FishRefactored;
import org.example.lsp.Walkable;
import org.example.isp.Device;
import org.example.isp.Phone;
import org.example.isp.DisposableCamera;
import org.example.isp.Turnable;
import org.example.isp.Chargeable;
import org.example.isp.PhoneRefactored;
import org.example.isp.DisposableCameraRefactored;
import org.example.dip.PaymentProcessor;
import org.example.dip.PaymentMethod;
import org.example.dip.PaymentProcessorRefactored;
import org.example.dip.CreditCardPaymentRefactored;
import org.example.dip.PayPalPayment;
import org.example.dip.CryptoPayment;

/**
 * Clase principal para probar la refactorización del código según los principios SOLID.
 * 
 * Este proyecto demuestra:
 * 
 * SRP (Single Responsibility Principle):
 * - UserValidator: Validación de usuarios
 * - UserRepository: Persistencia de datos
 * - NotificationService: Envío de notificaciones
 * - UserManager: Orquestación del flujo de negocio
 * 
 * OCP (Open/Closed Principle):
 * - Notification: Interfaz para tipos de notificación
 * - EmailNotification, SMSNotification, PushNotification: Implementaciones
 * - NotificationServiceOCP: Servicio que usa polimorfismo
 * 
 * LSP (Liskov Substitution Principle):
 * - Animal, Dog, Fish: Ejemplo que viola LSP
 * - AnimalRefactored, DogRefactored, FishRefactored: Versión refactorizada que cumple LSP
 * - Walkable: Interfaz para animales que pueden caminar
 * 
 * ISP (Interface Segregation Principle):
 * - Device, Phone, DisposableCamera: Ejemplo que viola ISP
 * - Turnable, Chargeable: Interfaces segregadas
 * - PhoneRefactored, DisposableCameraRefactored: Versión refactorizada que cumple ISP
 * 
 * DIP (Dependency Inversion Principle):
 * - PaymentProcessor, CreditCardPayment: Ejemplo que viola DIP
 * - PaymentMethod: Abstracción para métodos de pago
 * - PaymentProcessorRefactored: Versión refactorizada que cumple DIP
 * - CreditCardPaymentRefactored, PayPalPayment, CryptoPayment: Implementaciones concretas
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("EJEMPLO 1: PRINCIPIO SRP");
        System.out.println("========================================\n");
        
        // Crear instancias de las clases con responsabilidades separadas
        UserValidator validator = new UserValidator();
        UserRepository repository = new UserRepository();
        NotificationService notificationService = new NotificationService();
        
        // Crear UserManager con las dependencias inyectadas
        UserManager userManager = new UserManager(validator, repository, notificationService);
        
        System.out.println("=== Prueba con usuario válido ===");
        userManager.addUser("example@domain.com", "password123");
        
        System.out.println("\n=== Prueba con usuario inválido (email inválido) ===");
        userManager.addUser("invalid-email", "password123");
        
        System.out.println("\n=== Prueba con usuario inválido (contraseña corta) ===");
        userManager.addUser("valid@email.com", "1234");
        
        System.out.println("\n=== Prueba con usuario inválido (ambos inválidos) ===");
        userManager.addUser("invalid-email", "1234");
        
        System.out.println("\n\n========================================");
        System.out.println("EJEMPLO 2: PRINCIPIO OCP");
        System.out.println("========================================\n");
        
        // Crear instancias de diferentes tipos de notificación
        NotificationServiceOCP notificationServiceOCP = new NotificationServiceOCP();
        
        // Crear diferentes tipos de notificaciones
        Notification emailNotification = new EmailNotification();
        Notification smsNotification = new SMSNotification();
        Notification pushNotification = new PushNotification();
        
        System.out.println("=== Enviando notificación por Email ===");
        notificationServiceOCP.sendNotification(emailNotification, "Hello via Email!");
        
        System.out.println("\n=== Enviando notificación por SMS ===");
        notificationServiceOCP.sendNotification(smsNotification, "Hello via SMS!");
        
        System.out.println("\n=== Enviando notificación Push ===");
        notificationServiceOCP.sendNotification(pushNotification, "Hello via Push Notification!");
        
        System.out.println("\n=== Demostración de extensibilidad (sin modificar código existente) ===");
        // Ejemplo: Agregar un nuevo tipo de notificación sin modificar NotificationServiceOCP
        // Simplemente creamos una nueva clase que implementa Notification
        Notification faxNotification = new FaxNotification();
        notificationServiceOCP.sendNotification(faxNotification, "Hello via Fax!");
        
        System.out.println("\n\n========================================");
        System.out.println("EJEMPLO 3: PRINCIPIO LSP");
        System.out.println("========================================\n");
        
        System.out.println("--- Código que VIOLA LSP ---");
        System.out.println("(Este código tiene problemas porque Fish no puede caminar)\n");
        
        Animal dog = new Dog();
        Animal fish = new Fish();
        
        System.out.println("=== Perro (funciona correctamente) ===");
        dog.makeSound();
        dog.walk();
        
        System.out.println("\n=== Pez (viola LSP - lanza excepción) ===");
        fish.makeSound();
        try {
            fish.walk(); // Esto lanzará UnsupportedOperationException
        } catch (UnsupportedOperationException e) {
            System.out.println("ERROR: " + e.getMessage());
            System.out.println("Esto demuestra la violación del principio LSP.");
        }
        
        System.out.println("\n\n--- Código REFACTORIZADO que CUMPLE LSP ---");
        System.out.println("(Separamos los animales que caminan de los que no)\n");
        
        AnimalRefactored dogRefactored = new DogRefactored();
        AnimalRefactored fishRefactored = new FishRefactored();
        
        System.out.println("=== Perro (puede caminar y hacer sonidos) ===");
        dogRefactored.display();
        dogRefactored.makeSound();
        if (dogRefactored instanceof Walkable) {
            ((Walkable) dogRefactored).walk();
        }
        
        System.out.println("\n=== Pez (solo hace sonidos, no camina) ===");
        fishRefactored.display();
        fishRefactored.makeSound();
        // No intentamos hacer caminar al pez porque no implementa Walkable
        System.out.println("Fish doesn't implement Walkable - no walking attempted.");
        
        System.out.println("\n=== Demostración de sustitución (LSP cumplido) ===");
        // Podemos usar ambos animales como AnimalRefactored sin problemas
        AnimalRefactored[] animals = {dogRefactored, fishRefactored};
        for (AnimalRefactored animal : animals) {
            System.out.println("\nProcessing animal:");
            animal.display();
            animal.makeSound();
            if (animal instanceof Walkable) {
                ((Walkable) animal).walk();
            } else {
                System.out.println("This animal cannot walk.");
            }
        }
        
        System.out.println("\n\n========================================");
        System.out.println("EJEMPLO 4: PRINCIPIO ISP");
        System.out.println("========================================\n");
        
        System.out.println("--- Código que VIOLA ISP ---");
        System.out.println("(Este código tiene problemas porque DisposableCamera no puede cargarse)\n");
        
        Device phone = new Phone();
        Device camera = new DisposableCamera();
        
        System.out.println("=== Teléfono (funciona correctamente) ===");
        phone.turnOn();
        phone.charge();
        phone.turnOff();
        
        System.out.println("\n=== Cámara Desechable (viola ISP - lanza excepción) ===");
        camera.turnOn();
        try {
            camera.charge(); // Esto lanzará UnsupportedOperationException
        } catch (UnsupportedOperationException e) {
            System.out.println("ERROR: " + e.getMessage());
            System.out.println("Esto demuestra la violación del principio ISP.");
        }
        camera.turnOff();
        
        System.out.println("\n\n--- Código REFACTORIZADO que CUMPLE ISP ---");
        System.out.println("(Separamos las interfaces: Turnable y Chargeable)\n");
        
        Turnable phoneRefactored = new PhoneRefactored();
        Turnable cameraRefactored = new DisposableCameraRefactored();
        
        System.out.println("=== Teléfono (puede encenderse, apagarse y cargarse) ===");
        phoneRefactored.turnOn();
        if (phoneRefactored instanceof Chargeable) {
            ((Chargeable) phoneRefactored).charge();
        }
        phoneRefactored.turnOff();
        
        System.out.println("\n=== Cámara Desechable (solo puede encenderse y apagarse) ===");
        cameraRefactored.turnOn();
        // No intentamos cargar la cámara porque no implementa Chargeable
        System.out.println("DisposableCamera doesn't implement Chargeable - no charging attempted.");
        cameraRefactored.turnOff();
        
        System.out.println("\n=== Demostración de segregación de interfaces (ISP cumplido) ===");
        // Podemos usar ambos dispositivos como Turnable sin problemas
        Turnable[] devices = {phoneRefactored, cameraRefactored};
        for (Turnable device : devices) {
            System.out.println("\nProcessing device:");
            device.turnOn();
            if (device instanceof Chargeable) {
                ((Chargeable) device).charge();
            } else {
                System.out.println("This device cannot be charged.");
            }
            device.turnOff();
        }
        
        System.out.println("\n\n========================================");
        System.out.println("EJEMPLO 5: PRINCIPIO DIP");
        System.out.println("========================================\n");
        
        System.out.println("--- Código que VIOLA DIP ---");
        System.out.println("(PaymentProcessor depende directamente de CreditCardPayment)\n");
        
        PaymentProcessor processor = new PaymentProcessor();
        System.out.println("=== Procesando pago (solo tarjeta de crédito disponible) ===");
        processor.makePayment(150.0);
        System.out.println("PROBLEMA: No podemos cambiar el método de pago sin modificar PaymentProcessor");
        
        System.out.println("\n\n--- Código REFACTORIZADO que CUMPLE DIP ---");
        System.out.println("(PaymentProcessor depende de la abstracción PaymentMethod)\n");
        
        // Crear diferentes métodos de pago
        PaymentMethod creditCard = new CreditCardPaymentRefactored();
        PaymentMethod paypal = new PayPalPayment();
        PaymentMethod crypto = new CryptoPayment();
        
        // Crear procesadores con diferentes métodos de pago
        PaymentProcessorRefactored creditCardProcessor = new PaymentProcessorRefactored(creditCard);
        PaymentProcessorRefactored paypalProcessor = new PaymentProcessorRefactored(paypal);
        PaymentProcessorRefactored cryptoProcessor = new PaymentProcessorRefactored(crypto);
        
        System.out.println("=== Procesando pago con Tarjeta de Crédito ===");
        creditCardProcessor.makePayment(150.0);
        
        System.out.println("\n=== Procesando pago con PayPal ===");
        paypalProcessor.makePayment(200.0);
        
        System.out.println("\n=== Procesando pago con Criptomoneda ===");
        cryptoProcessor.makePayment(300.0);
        
        System.out.println("\n=== Demostración de inversión de dependencias (DIP cumplido) ===");
        // Podemos usar cualquier implementación de PaymentMethod sin modificar PaymentProcessorRefactored
        PaymentMethod[] paymentMethods = {creditCard, paypal, crypto};
        PaymentProcessorRefactored[] processors = {
            new PaymentProcessorRefactored(creditCard),
            new PaymentProcessorRefactored(paypal),
            new PaymentProcessorRefactored(crypto)
        };
        
        String[] methodNames = {"Credit Card", "PayPal", "Cryptocurrency"};
        for (int i = 0; i < processors.length; i++) {
            System.out.println("\nProcessing payment with " + methodNames[i] + ":");
            processors[i].makePayment(100.0 + (i * 50));
        }
        
        System.out.println("\n=== Ventaja: Nuevos métodos de pago se pueden agregar sin modificar PaymentProcessorRefactored ===");
        System.out.println("Simplemente creamos una nueva clase que implementa PaymentMethod");
        System.out.println("y la inyectamos en PaymentProcessorRefactored.");
    }
}
