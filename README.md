# Proyecto: Aplicación de los Principios SOLID (SRP, OCP, LSP, ISP y DIP)

## Descripción del Proyecto

Este proyecto demuestra la aplicación de los cinco principios SOLID mediante ejemplos prácticos:

1. **SRP (Single Responsibility Principle)**: Refactorización de un sistema de gestión de usuarios
2. **OCP (Open/Closed Principle)**: Sistema de notificaciones extensible sin modificar código existente
3. **LSP (Liskov Substitution Principle)**: Sistema de animales donde las subclases son sustituibles por sus clases base
4. **ISP (Interface Segregation Principle)**: Sistema de dispositivos con interfaces segregadas
5. **DIP (Dependency Inversion Principle)**: Sistema de pagos con inversión de dependencias

## Objetivos

### Objetivo 1: SRP (Single Responsibility Principle)
Refactorizar una clase `UserManager` que tenía múltiples responsabilidades (validación, persistencia y notificaciones) en clases independientes, cada una con una única responsabilidad.

### Objetivo 2: OCP (Open/Closed Principle)
Refactorizar un sistema de notificaciones para que pueda extenderse con nuevos tipos de notificación sin modificar el código existente.

### Objetivo 3: LSP (Liskov Substitution Principle)
Refactorizar un sistema de animales para que las subclases sean completamente sustituibles por sus clases base sin alterar el comportamiento del programa.

### Objetivo 4: ISP (Interface Segregation Principle)
Refactorizar un sistema de dispositivos para que las clases solo implementen las interfaces que realmente necesitan, evitando métodos innecesarios.

### Objetivo 5: DIP (Dependency Inversion Principle)
Refactorizar un sistema de pagos para que los módulos de alto nivel dependan de abstracciones en lugar de implementaciones concretas.

## Parte 1: Principio SRP (Single Responsibility Principle)

### Problema Identificado

#### Código Inicial (Violación del SRP)

La clase `UserManager` original combinaba tres responsabilidades diferentes:

1. **Validación**: Verificar formato de email y longitud de contraseña
2. **Persistencia**: Guardar usuarios en la base de datos
3. **Notificaciones**: Enviar correos de bienvenida

**Problemas:**
- Múltiples razones para cambiar la clase
- Alto acoplamiento entre funcionalidades
- Dificultad para probar cada funcionalidad de forma independiente
- Baja cohesión en el diseño

### Solución Implementada

#### Arquitectura Refactorizada

El código fue dividido en cuatro clases, cada una con una única responsabilidad:

#### 1. **UserValidator**
- **Responsabilidad**: Validar datos de usuarios
- **Razón para cambiar**: Cambios en las reglas de validación (formato de email, requisitos de contraseña)
- **Métodos**:
  - `isValidEmail(String email)`: Valida formato de email
  - `isValidPassword(String password)`: Valida longitud mínima de contraseña
  - `validate(String email, String password)`: Valida ambos campos

#### 2. **UserRepository**
- **Responsabilidad**: Persistencia de datos de usuarios
- **Razón para cambiar**: Cambios en el sistema de almacenamiento (BD, archivos, APIs)
- **Métodos**:
  - `save(String email, String password)`: Guarda usuario en la base de datos

#### 3. **NotificationService**
- **Responsabilidad**: Envío de notificaciones
- **Razón para cambiar**: Cambios en el sistema de notificaciones (email, SMS, push)
- **Métodos**:
  - `sendWelcomeEmail(String email)`: Envía correo de bienvenida

#### 4. **UserManager**
- **Responsabilidad**: Orquestar el flujo de negocio
- **Razón para cambiar**: Cambios en el flujo de agregar usuarios
- **Métodos**:
  - `addUser(String email, String password)`: Coordina validación → persistencia → notificación

## Estructura del Proyecto

```
src/main/java/org/example/
├── Main.java                    # Clase principal para pruebas (SRP, OCP y LSP)
│
├── [SRP] Paquete org.example.srp:
│   ├── UserManager.java             # Orquestador del flujo de negocio
│   ├── UserValidator.java           # Validación de usuarios
│   ├── UserRepository.java          # Persistencia de datos
│   └── NotificationService.java     # Servicio de notificaciones (versión SRP)
│
├── [OCP] Paquete org.example.ocp:
│   ├── Notification.java              # Interfaz para tipos de notificación
│   ├── EmailNotification.java        # Implementación: Email
│   ├── SMSNotification.java           # Implementación: SMS
│   ├── PushNotification.java          # Implementación: Push
│   ├── FaxNotification.java           # Implementación: Fax (ejemplo de extensión)
│   └── NotificationServiceOCP.java   # Servicio que usa polimorfismo
│
├── [LSP] Paquete org.example.lsp:
│   ├── Animal.java                    # Clase base (versión que viola LSP)
│   ├── Dog.java                       # Perro (versión que viola LSP)
│   ├── Fish.java                      # Pez (versión que viola LSP)
│   ├── Walkable.java                  # Interfaz para animales que caminan
│   ├── AnimalRefactored.java          # Clase base refactorizada (cumple LSP)
│   ├── DogRefactored.java             # Perro refactorizado (cumple LSP)
│   └── FishRefactored.java            # Pez refactorizado (cumple LSP)
│
├── [ISP] Paquete org.example.isp:
│   ├── Device.java                     # Interfaz que viola ISP
│   ├── Phone.java                      # Teléfono (versión que viola ISP)
│   ├── DisposableCamera.java           # Cámara desechable (versión que viola ISP)
│   ├── Turnable.java                   # Interfaz segregada: dispositivos que se encienden/apagan
│   ├── Chargeable.java                 # Interfaz segregada: dispositivos recargables
│   ├── PhoneRefactored.java            # Teléfono refactorizado (cumple ISP)
│   └── DisposableCameraRefactored.java # Cámara refactorizada (cumple ISP)
│
└── [DIP] Paquete org.example.dip:
    ├── CreditCardPayment.java          # Implementación concreta (versión que viola DIP)
    ├── PaymentProcessor.java           # Clase de alto nivel (versión que viola DIP)
    ├── PaymentMethod.java              # Abstracción para métodos de pago
    ├── CreditCardPaymentRefactored.java # Implementación: Tarjeta de crédito
    ├── PayPalPayment.java              # Implementación: PayPal
    ├── CryptoPayment.java              # Implementación: Criptomoneda
    └── PaymentProcessorRefactored.java # Clase de alto nivel refactorizada (cumple DIP)
```

## Cómo Ejecutar

### Opción 1: Usando Maven
```bash
mvn compile exec:java -Dexec.mainClass=org.example.Main
```

### Opción 2: Usando javac y java directamente
```bash
# Compilar
javac -d target/classes -sourcepath src/main/java src/main/java/org/example/*.java

# Ejecutar
java -cp target/classes org.example.Main
```

## Salida Esperada

El programa ejecuta tres ejemplos:

### Ejemplo 1: SRP (Single Responsibility Principle)
1. **Usuario válido**: Se valida, guarda y envía notificación
2. **Email inválido**: Se rechaza la operación
3. **Contraseña corta**: Se rechaza la operación
4. **Ambos inválidos**: Se rechaza la operación

### Ejemplo 2: OCP (Open/Closed Principle)
1. **Notificación por Email**: Se envía correctamente
2. **Notificación por SMS**: Se envía correctamente
3. **Notificación Push**: Se envía correctamente
4. **Notificación por Fax**: Demuestra extensibilidad sin modificar código existente

### Ejemplo 3: LSP (Liskov Substitution Principle)
1. **Código que viola LSP**: Muestra cómo Fish lanza excepción al intentar caminar
2. **Código refactorizado**: Demuestra que todos los animales funcionan correctamente
3. **Sustitución**: Prueba que las subclases pueden sustituir a la clase base sin problemas

### Ejemplo 4: ISP (Interface Segregation Principle)
1. **Código que viola ISP**: Muestra cómo DisposableCamera lanza excepción al intentar cargarse
2. **Código refactorizado**: Demuestra que los dispositivos solo implementan lo que necesitan
3. **Segregación**: Prueba que las interfaces segregadas funcionan correctamente

### Ejemplo 5: DIP (Dependency Inversion Principle)
1. **Código que viola DIP**: Muestra cómo PaymentProcessor depende directamente de CreditCardPayment
2. **Código refactorizado**: Demuestra que PaymentProcessor depende de la abstracción PaymentMethod
3. **Inversión de dependencias**: Prueba que se pueden usar diferentes métodos de pago sin modificar PaymentProcessor

### Ejemplo de Salida Completa:
```
========================================
EJEMPLO 1: PRINCIPIO SRP
========================================

=== Prueba con usuario válido ===
Saving user to the database...
Email: example@domain.com
Password: password123
Sending welcome email to example@domain.com

=== Prueba con usuario inválido (email inválido) ===
Invalid email or password. User not added.

=== Prueba con usuario inválido (contraseña corta) ===
Invalid email or password. User not added.

=== Prueba con usuario inválido (ambos inválidos) ===
Invalid email or password. User not added.

========================================
EJEMPLO 2: PRINCIPIO OCP
========================================

=== Enviando notificación por Email ===
Sending Email: Hello via Email!

=== Enviando notificación por SMS ===
Sending SMS: Hello via SMS!

=== Enviando notificación Push ===
Sending Push Notification: Hello via Push Notification!

=== Demostración de extensibilidad (sin modificar código existente) ===
Sending Fax: Hello via Fax!
```

## Parte 2: Principio OCP (Open/Closed Principle)

### Problema Identificado

#### Código Inicial (Violación del OCP)

Un sistema de notificaciones que usaba condicionales para cada tipo:

```java
class NotificationService {
    public void sendNotification(String type, String message) {
        if (type.equals("Email")) {
            System.out.println("Sending Email: " + message);
        } else if (type.equals("SMS")) {
            System.out.println("Sending SMS: " + message);
        } else if (type.equals("Push")) {
            System.out.println("Sending Push Notification: " + message);
        } else {
            System.out.println("Invalid notification type!");
        }
    }
}
```

**Problemas:**
- Cada vez que se agrega un nuevo tipo de notificación, se debe modificar `NotificationService`
- Violación del principio OCP: la clase no está cerrada para modificaciones
- Alta probabilidad de introducir errores al modificar la lógica existente
- Dificultad para mantener el código a medida que se agregan más métodos

### Solución Implementada

#### Arquitectura Refactorizada

El código fue refactorizado usando polimorfismo:

1. **Interfaz `Notification`**: Define el contrato para todos los tipos de notificación
2. **Implementaciones**: `EmailNotification`, `SMSNotification`, `PushNotification`, `FaxNotification`
3. **`NotificationServiceOCP`**: Usa polimorfismo en lugar de condicionales

#### Ventajas de la Solución:

- **Extensibilidad**: Nuevos tipos de notificación se agregan creando nuevas clases que implementan `Notification`
- **Sin Modificaciones**: `NotificationServiceOCP` no necesita modificarse al agregar nuevos tipos
- **Menos Errores**: No se toca código existente, reduciendo la probabilidad de bugs
- **Polimorfismo**: El código usa el poder del polimorfismo de Java

## Reflexión sobre los Principios SOLID

## Reflexión sobre el Principio SRP

### ¿Qué es el SRP?

El **Single Responsibility Principle (SRP)** establece que:
> "Una clase debe tener una única razón para cambiar."

Esto significa que cada clase debe tener una única responsabilidad o propósito bien definido.

### Beneficios Obtenidos

#### 1. **Mantenibilidad Mejorada**
- Los cambios en las reglas de validación solo afectan a `UserValidator`
- Los cambios en el almacenamiento solo afectan a `UserRepository`
- Los cambios en notificaciones solo afectan a `NotificationService`
- El flujo de negocio se modifica solo en `UserManager`

#### 2. **Testabilidad**
- Cada clase se puede probar de forma independiente
- Los tests unitarios son más simples y enfocados
- Es fácil crear mocks para las dependencias

#### 3. **Reutilización**
- `UserValidator` puede usarse en otros contextos (login, actualización de perfil)
- `NotificationService` puede enviar diferentes tipos de notificaciones
- `UserRepository` puede ser reemplazado por diferentes implementaciones

#### 4. **Bajo Acoplamiento**
- Las clases tienen dependencias claras y explícitas
- Cambios en una clase no afectan directamente a otras
- Facilita la inyección de dependencias

#### 5. **Alta Cohesión**
- Cada clase agrupa funcionalidades relacionadas
- Los métodos de una clase trabajan juntos hacia un objetivo común

### Lecciones Aprendidas

1. **Identificar Responsabilidades**: Es crucial analizar qué hace cada clase y si tiene múltiples razones para cambiar.

2. **Separación Clara**: No se trata solo de dividir código, sino de separar responsabilidades que cambian por diferentes motivos.

3. **Diseño Flexible**: El código refactorizado es más flexible y fácil de extender sin modificar código existente.

4. **Principio de Abierto/Cerrado**: Al separar responsabilidades, podemos extender funcionalidades (como agregar validaciones adicionales) sin modificar código existente.

### Desafíos y Consideraciones

- **No sobre-ingeniería**: No debemos crear clases innecesarias. La separación debe tener sentido.
- **Balance**: Encontrar el equilibrio entre demasiadas clases pequeñas y clases con múltiples responsabilidades.
- **Dependencias**: Gestionar correctamente las dependencias entre clases (inyección de dependencias).

## Reflexión sobre el Principio OCP

### ¿Qué es el OCP?

El **Open/Closed Principle (OCP)** establece que:
> "Las entidades de software (clases, módulos, funciones) deben estar abiertas para extensión, pero cerradas para modificación."

Esto significa que el código debe poder extenderse con nuevas funcionalidades sin modificar el código existente.

### Beneficios Obtenidos

#### 1. **Extensibilidad sin Modificación**
- Nuevos tipos de notificación se agregan creando nuevas clases
- No es necesario modificar `NotificationServiceOCP` para agregar funcionalidades
- El código existente permanece estable y probado

#### 2. **Reducción de Errores**
- Al no modificar código existente, se reduce la probabilidad de introducir bugs
- El código probado y funcionando no se toca
- Los cambios están aislados en nuevas clases

#### 3. **Flexibilidad**
- Fácil agregar nuevos tipos de notificación (WhatsApp, Telegram, etc.)
- Cada implementación puede tener su propia lógica compleja
- El sistema se adapta a nuevos requisitos sin reescribir código

#### 4. **Mantenibilidad**
- Código más fácil de mantener al tener responsabilidades claras
- Cada tipo de notificación es independiente
- Fácil identificar dónde hacer cambios

### Lecciones Aprendidas

1. **Polimorfismo es Clave**: El uso de interfaces y polimorfismo permite extensibilidad sin modificación.

2. **Diseño para el Futuro**: Aunque no sepamos todos los tipos de notificación, diseñamos para que sea fácil agregarlos.

3. **Evitar Condicionales**: Los if/else para tipos diferentes son una señal de que se puede aplicar OCP.

4. **Interfaces como Contratos**: Las interfaces definen contratos claros que permiten múltiples implementaciones.

### Relación entre SRP y OCP

- **SRP** nos ayuda a separar responsabilidades, lo que facilita aplicar **OCP**
- **OCP** requiere que las clases tengan responsabilidades bien definidas (SRP)
- Ambos principios trabajan juntos para crear código mantenible y extensible

## Parte 3: Principio LSP (Liskov Substitution Principle)

### Problema Identificado

#### Código Inicial (Violación del LSP)

Un sistema de animales donde la clase base `Animal` tiene un método `walk()` que no todos los animales pueden realizar:

```java
abstract class Animal {
    public abstract void makeSound();
    public abstract void walk();  // PROBLEMA: No todos los animales caminan
}

class Dog extends Animal {
    @Override
    public void walk() {
        System.out.println("Dog is walking.");
    }
}

class Fish extends Animal {
    @Override
    public void walk() {
        throw new UnsupportedOperationException("Fish can't walk.");
    }
}
```

**Problemas:**
- La clase `Fish` hereda `walk()` pero no puede implementarlo correctamente
- Esto viola el principio LSP porque `Fish` no es completamente sustituible por `Animal`
- Cuando se usa `Fish` como `Animal` y se llama a `walk()`, se lanza una excepción
- Esto rompe el contrato esperado de la clase base

### Solución Implementada

#### Arquitectura Refactorizada

El código fue refactorizado separando las responsabilidades:

1. **Clase base `AnimalRefactored`**: Solo contiene métodos que todos los animales pueden realizar (`makeSound()`, `display()`)
2. **Interfaz `Walkable`**: Define el contrato para animales que pueden caminar
3. **Implementaciones**: Solo los animales que realmente pueden caminar implementan `Walkable`

```java
abstract class AnimalRefactored {
    public abstract void makeSound();
    public abstract void display();
}

interface Walkable {
    void walk();
}

class DogRefactored extends AnimalRefactored implements Walkable {
    // Puede caminar y hacer sonidos
}

class FishRefactored extends AnimalRefactored {
    // Solo puede hacer sonidos, NO implementa Walkable
}
```

#### Ventajas de la Solución:

- **Sustituibilidad**: Todas las subclases pueden ser sustituidas por `AnimalRefactored` sin problemas
- **Sin Excepciones**: No hay necesidad de lanzar excepciones porque el contrato es correcto
- **Separación Clara**: Los animales que caminan se identifican claramente implementando `Walkable`
- **Cumple LSP**: Las clases derivadas no rompen el contrato de la clase base

## Reflexión sobre el Principio LSP

### ¿Qué es el LSP?

El **Liskov Substitution Principle (LSP)** establece que:
> "Las clases derivadas deben ser sustituibles por sus clases base sin alterar el comportamiento del programa."

Esto significa que cualquier instancia de una clase derivada debe poder usarse en lugar de una instancia de la clase base sin que el programa falle o se comporte de manera inesperada.

### Beneficios Obtenidos

#### 1. **Sustituibilidad Garantizada**
- Cualquier subclase puede usarse donde se espera la clase base
- No hay sorpresas ni comportamientos inesperados
- El código que usa la clase base funciona con todas las subclases

#### 2. **Sin Excepciones Inesperadas**
- No hay necesidad de lanzar `UnsupportedOperationException`
- El contrato de la clase base se respeta completamente
- El código es más robusto y predecible

#### 3. **Diseño Correcto de Jerarquías**
- Las jerarquías de herencia reflejan correctamente las relaciones del mundo real
- Solo se hereda lo que realmente aplica a todas las subclases
- Las interfaces separan funcionalidades opcionales

#### 4. **Polimorfismo Seguro**
- El polimorfismo funciona correctamente sin errores en tiempo de ejecución
- Se puede iterar sobre una colección de objetos base sin preocuparse por excepciones
- El código es más confiable y fácil de mantener

### Lecciones Aprendidas

1. **No Forzar Funcionalidades**: No debemos forzar que todas las subclases implementen métodos que no aplican a todas.

2. **Usar Interfaces para Funcionalidades Opcionales**: Si una funcionalidad no aplica a todas las subclases, usar una interfaz separada.

3. **Diseñar Contratos Correctos**: La clase base debe definir solo lo que realmente aplica a todas las subclases.

4. **Prevenir Violaciones**: Si una subclase necesita lanzar una excepción o devolver null para un método de la clase base, el diseño está mal.

### Relación entre SRP, OCP y LSP

- **SRP** nos ayuda a separar responsabilidades, lo que facilita aplicar **OCP** y **LSP**
- **OCP** requiere que las clases tengan responsabilidades bien definidas (SRP) y sean sustituibles (LSP)
- **LSP** asegura que las extensiones (OCP) no rompan el contrato de la clase base
- Los tres principios trabajan juntos para crear código mantenible, extensible y robusto

## Parte 4: Principio ISP (Interface Segregation Principle)

### Problema Identificado

#### Código Inicial (Violación del ISP)

Un sistema de dispositivos donde la interfaz `Device` incluye métodos que no todos los dispositivos necesitan:

```java
interface Device {
    void turnOn();
    void turnOff();
    void charge();  // PROBLEMA: No todos los dispositivos pueden cargarse
}

class Phone implements Device {
    // Implementa todos los métodos correctamente
}

class DisposableCamera implements Device {
    @Override
    public void charge() {
        throw new UnsupportedOperationException("Disposable cameras cannot be charged.");
    }
}
```

**Problemas:**
- La interfaz `Device` incluye `charge()` que no aplica a todos los dispositivos
- `DisposableCamera` está obligada a implementar `charge()` aunque no lo necesita
- Esto viola el principio ISP porque las clases dependen de métodos que no usan
- Cuando se intenta cargar una cámara desechable, se lanza una excepción

### Solución Implementada

#### Arquitectura Refactorizada

El código fue refactorizado segregando las interfaces:

1. **Interfaz `Turnable`**: Define el contrato para dispositivos que pueden encenderse/apagarse
2. **Interfaz `Chargeable`**: Define el contrato para dispositivos recargables
3. **Implementaciones**: Las clases implementan solo las interfaces que realmente necesitan

```java
interface Turnable {
    void turnOn();
    void turnOff();
}

interface Chargeable {
    void charge();
}

class PhoneRefactored implements Turnable, Chargeable {
    // Implementa ambas interfaces porque los teléfonos pueden hacer ambas cosas
}

class DisposableCameraRefactored implements Turnable {
    // Solo implementa Turnable porque las cámaras desechables no se recargan
}
```

#### Ventajas de la Solución:

- **Sin Métodos Innecesarios**: Las clases solo implementan lo que realmente necesitan
- **Sin Excepciones**: No hay necesidad de lanzar excepciones porque no se implementan métodos innecesarios
- **Interfaces Específicas**: Cada interfaz tiene un propósito claro y específico
- **Cumple ISP**: Las clases no dependen de métodos que no usan

## Reflexión sobre el Principio ISP

### ¿Qué es el ISP?

El **Interface Segregation Principle (ISP)** establece que:
> "Una clase no debe ser forzada a implementar interfaces que no utiliza."

Esto significa que las interfaces deben ser específicas y cohesivas, conteniendo solo los métodos que realmente necesitan las clases que las implementan.

### Beneficios Obtenidos

#### 1. **Interfaces Específicas y Cohesivas**
- Cada interfaz tiene un propósito claro y bien definido
- Las interfaces son más pequeñas y fáciles de entender
- No hay métodos "fantasma" que las clases no usan

#### 2. **Sin Implementaciones Vacías o con Excepciones**
- No hay necesidad de implementar métodos que lanzan excepciones
- No hay métodos que simplemente devuelven null o no hacen nada
- El código es más limpio y expresivo

#### 3. **Mayor Flexibilidad**
- Las clases pueden implementar múltiples interfaces según sus necesidades
- Fácil agregar nuevas funcionalidades sin modificar interfaces existentes
- El sistema es más modular y adaptable

#### 4. **Mejor Mantenibilidad**
- Cambios en una interfaz solo afectan a las clases que realmente la usan
- Es más fácil identificar qué clases se ven afectadas por cambios
- El código es más fácil de mantener y extender

### Lecciones Aprendidas

1. **Dividir Interfaces Grandes**: Si una interfaz tiene métodos que no todas las clases necesitan, dividirla en interfaces más pequeñas.

2. **Interfaces Específicas**: Crear interfaces que representen funcionalidades específicas en lugar de interfaces generales.

3. **Composición de Interfaces**: Las clases pueden implementar múltiples interfaces para obtener solo las funcionalidades que necesitan.

4. **Evitar "Fat Interfaces"**: Las interfaces grandes con muchos métodos suelen violar ISP. Es mejor tener varias interfaces pequeñas.

### Relación entre SRP, OCP, LSP e ISP

- **SRP** nos ayuda a separar responsabilidades, lo que facilita aplicar **OCP**, **LSP** e **ISP**
- **OCP** requiere que las clases tengan responsabilidades bien definidas (SRP) y sean sustituibles (LSP)
- **LSP** asegura que las extensiones (OCP) no rompan el contrato de la clase base
- **ISP** complementa **LSP** asegurando que las interfaces sean específicas y no fuercen implementaciones innecesarias
- Los cuatro principios trabajan juntos para crear código mantenible, extensible, robusto y bien estructurado

## Parte 5: Principio DIP (Dependency Inversion Principle)

### Problema Identificado

#### Código Inicial (Violación del DIP)

Un sistema de pagos donde la clase de alto nivel `PaymentProcessor` depende directamente de una implementación concreta:

```java
class CreditCardPayment {
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
    }
}

class PaymentProcessor {
    private CreditCardPayment payment;
    
    public PaymentProcessor() {
        this.payment = new CreditCardPayment(); // Dependencia directa
    }
    
    public void makePayment(double amount) {
        payment.processPayment(amount);
    }
}
```

**Problemas:**
- `PaymentProcessor` depende directamente de `CreditCardPayment` (implementación concreta)
- No se pueden agregar nuevos métodos de pago sin modificar `PaymentProcessor`
- Es difícil realizar pruebas unitarias (no se puede hacer mock)
- El sistema es rígido y difícil de extender

### Solución Implementada

#### Arquitectura Refactorizada

El código fue refactorizado introduciendo una abstracción:

1. **Interfaz `PaymentMethod`**: Define el contrato para métodos de pago (abstracción)
2. **Implementaciones concretas**: `CreditCardPaymentRefactored`, `PayPalPayment`, `CryptoPayment`
3. **`PaymentProcessorRefactored`**: Depende de la abstracción, no de implementaciones concretas

```java
interface PaymentMethod {
    void processPayment(double amount);
}

class PaymentProcessorRefactored {
    private final PaymentMethod paymentMethod;
    
    public PaymentProcessorRefactored(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod; // Depende de la abstracción
    }
    
    public void makePayment(double amount) {
        paymentMethod.processPayment(amount);
    }
}
```

#### Ventajas de la Solución:

- **Inversión de Dependencias**: Los módulos de alto nivel dependen de abstracciones
- **Flexibilidad**: Se pueden agregar nuevos métodos de pago sin modificar `PaymentProcessorRefactored`
- **Testabilidad**: Fácil crear mocks para pruebas unitarias
- **Extensibilidad**: El sistema es fácil de extender con nuevas implementaciones

## Reflexión sobre el Principio DIP

### ¿Qué es el DIP?

El **Dependency Inversion Principle (DIP)** establece que:
> "Los módulos de alto nivel no deben depender de módulos de bajo nivel. Ambos deben depender de abstracciones."
> "Las abstracciones no deben depender de detalles. Los detalles deben depender de abstracciones."

Esto significa que las clases de alto nivel (que orquestan la lógica de negocio) no deben depender directamente de clases de bajo nivel (implementaciones concretas), sino de abstracciones (interfaces o clases abstractas).

### Beneficios Obtenidos

#### 1. **Desacoplamiento**
- Las clases de alto nivel no están acopladas a implementaciones específicas
- Cambios en las implementaciones de bajo nivel no afectan a las clases de alto nivel
- El sistema es más flexible y adaptable

#### 2. **Inyección de Dependencias**
- Las dependencias se inyectan desde fuera, no se crean dentro de la clase
- Facilita el cambio de implementaciones en tiempo de ejecución
- Permite usar diferentes implementaciones según el contexto

#### 3. **Testabilidad Mejorada**
- Fácil crear mocks o stubs para las abstracciones
- Las pruebas unitarias son más simples y aisladas
- No hay necesidad de usar implementaciones reales en las pruebas

#### 4. **Extensibilidad**
- Nuevas implementaciones se pueden agregar sin modificar código existente
- El sistema es abierto para extensión (OCP)
- Fácil agregar nuevas funcionalidades

### Lecciones Aprendidas

1. **Depender de Abstracciones**: Siempre que sea posible, las clases deben depender de interfaces o clases abstractas, no de clases concretas.

2. **Inyección de Dependencias**: Las dependencias deben inyectarse desde fuera (constructor, setter, parámetro) en lugar de crearse dentro de la clase.

3. **Separar Abstracciones de Implementaciones**: Las abstracciones definen el "qué", las implementaciones definen el "cómo".

4. **Principio de Inversión**: Los módulos de alto nivel definen las abstracciones que necesitan, y los módulos de bajo nivel las implementan.

### Relación entre todos los Principios SOLID

- **SRP** nos ayuda a separar responsabilidades, lo que facilita aplicar los demás principios
- **OCP** requiere que las clases tengan responsabilidades bien definidas (SRP) y sean sustituibles (LSP)
- **LSP** asegura que las extensiones (OCP) no rompan el contrato de la clase base
- **ISP** complementa **LSP** asegurando que las interfaces sean específicas y no fuercen implementaciones innecesarias
- **DIP** completa el conjunto asegurando que las clases dependan de abstracciones, facilitando **OCP**, **LSP** e **ISP**
- Los cinco principios trabajan juntos de manera sinérgica para crear código mantenible, extensible, robusto, bien estructurado y desacoplado

## Conceptos SOLID Aplicados

Este proyecto demuestra la aplicación práctica de los cinco principios SOLID:

- **SRP (Single Responsibility Principle)**: Cada clase tiene una única responsabilidad
  - `UserValidator`: Solo valida
  - `UserRepository`: Solo persiste
  - `NotificationService`: Solo notifica
  - `UserManager`: Solo orquesta

- **OCP (Open/Closed Principle)**: Abierto para extensión, cerrado para modificación
  - `NotificationServiceOCP`: No se modifica al agregar nuevos tipos
  - `Notification`: Interfaz que permite múltiples implementaciones
  - Nuevos tipos de notificación se agregan sin tocar código existente

- **LSP (Liskov Substitution Principle)**: Las subclases son sustituibles por sus clases base
  - `AnimalRefactored`: Clase base con contrato correcto
  - `DogRefactored`, `FishRefactored`: Subclases completamente sustituibles
  - `Walkable`: Interfaz para funcionalidad opcional (caminar)
  - No hay excepciones inesperadas al usar subclases

- **ISP (Interface Segregation Principle)**: Las clases solo implementan lo que necesitan
  - `Turnable`, `Chargeable`: Interfaces segregadas y específicas
  - `PhoneRefactored`: Implementa ambas interfaces (puede encenderse y cargarse)
  - `DisposableCameraRefactored`: Solo implementa `Turnable` (no puede cargarse)
  - No hay métodos innecesarios ni excepciones

- **DIP (Dependency Inversion Principle)**: Los módulos de alto nivel dependen de abstracciones
  - `PaymentMethod`: Abstracción para métodos de pago
  - `PaymentProcessorRefactored`: Depende de la abstracción, no de implementaciones concretas
  - `CreditCardPaymentRefactored`, `PayPalPayment`, `CryptoPayment`: Implementaciones concretas
  - Nuevos métodos de pago se pueden agregar sin modificar `PaymentProcessorRefactored`

## Próximos Pasos Sugeridos

1. Implementar interfaces para mejorar el desacoplamiento
2. Agregar tests unitarios para cada clase
3. Implementar manejo de excepciones más robusto
4. Agregar logging para mejor trazabilidad

## Autor

Proyecto educativo para demostrar la aplicación completa de los cinco principios SOLID (SRP, OCP, LSP, ISP y DIP).

## Licencia

Este proyecto es de carácter educativo.