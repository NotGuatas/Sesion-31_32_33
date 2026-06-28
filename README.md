# Principios SOLID en Java

Aplicación práctica de los 5 principios SOLID refactorizando código base con violaciones de diseño.



## SRP — Single Responsibility Principle
**"Una clase debe tener una única razón para cambiar."**

Se refactorizó `UserManager` que tenía 3 responsabilidades mezcladas en una sola clase.
Se separó en: `UserValidator` (validar), `UserRepository` (guardar), `NotificationService` (notificar) y `UserManager` (coordinar).
Esto hace que cada clase pueda cambiar de forma independiente sin afectar a las demás.



## OCP — Open/Closed Principle
**"Las entidades deben estar abiertas para extensión, pero cerradas para modificación."**

Se refactorizó `NotificationService` que usaba condicionales para cada tipo de notificación.
Se creó la interfaz `Notification` y clases independientes por cada tipo.
Ahora agregar un nuevo tipo de notificación no requiere tocar el código existente.



## LSP — Liskov Substitution Principle
**"Las clases derivadas deben ser sustituibles por sus clases base."**

Se refactorizó una jerarquía donde `Fish` heredaba `walk()` de `Animal` y lanzaba una excepción.
Se separó en la interfaz `Animal` (makeSound) y la interfaz `Walkable` (walk).
Ahora cada clase solo implementa lo que realmente puede hacer, sin excepciones en tiempo de ejecución.



## ISP — Interface Segregation Principle
**"Una clase no debe ser forzada a implementar interfaces que no utiliza."**

Se refactorizó la interfaz `Device` que incluía `charge()` para todos los dispositivos.
Se separó en `Switchable` (encender/apagar) y `Chargeable` (cargar).
`DisposableCamera` ahora solo implementa `Switchable` sin verse obligada a implementar `charge()`.


## DIP — Dependency Inversion Principle
**"Los módulos de alto nivel no deben depender de módulos de bajo nivel. Ambos deben depender de abstracciones."**

Se refactorizó `PaymentProcessor` que dependía directamente de `CreditCardPayment`.
Se creó la interfaz `PaymentMethod` y `PaymentProcessor` ahora recibe cualquier implementación por constructor.
Agregar `PayPalPayment` o `CryptoPayment` no requiere modificar `PaymentProcessor`.