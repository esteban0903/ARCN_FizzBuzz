# Resumen de cambios y buenas prácticas

> Este documento resume, en un lenguaje sencillo, los principales cambios y buenas prácticas que aplicamos en el desarrollo del proyecto FizzBuzz.

## ¿Qué hicimos?

- **Organizamos el proyecto usando Maven**, lo que facilita la gestión de dependencias y la ejecución de pruebas.
- **Creamos la clase principal FizzBuzz** con una lógica clara y fácil de entender para resolver el clásico problema de FizzBuzz.
- **Agregamos pruebas automáticas** usando JUnit para verificar que el código funciona correctamente en diferentes casos, incluyendo números negativos y el cero.
- **Dividimos la lógica en métodos**: por ejemplo, la verificación de múltiplos se hace en un método aparte, lo que hace el código más limpio y reutilizable.
- **Usamos nombres descriptivos** para métodos y variables, facilitando la lectura y el mantenimiento.
- **Probamos todos los casos importantes**: no solo los positivos, sino también los negativos y los límites.

## Buenas prácticas aplicadas

- **Código limpio y legible**: evitamos repeticiones y usamos constantes para los valores de salida.
- **Separación de responsabilidades**: cada método tiene una función clara.
- **Pruebas unitarias**: aseguramos que cada parte del código haga lo que debe, y que los cambios futuros no rompan lo que ya funciona.
- **Uso de herramientas modernas**: como Maven y JUnit, que son estándares en la industria.

---

Gracias a estos cambios, el proyecto es más fácil de entender, mantener y ampliar. 