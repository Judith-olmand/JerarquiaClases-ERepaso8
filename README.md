# Jerarquía de Clases y Polimorfismo (Repaso 8)

Programa en Java que implementa una estructura de herencia avanzada utilizando clases abstractas para gestionar diferentes tipos de empleados y sus esquemas salariales.

## 🚀 Funcionalidades
* **Abstracción de Datos:** Define una clase base `Empleado` de tipo `abstract`, que sirve como plantilla obligatoria pero no permite ser instanciada por sí misma.
* **Especialización (Herencia):** Implementa dos tipos de empleados con lógicas de cálculo diferenciadas:
    * **Empleado Fijo:** Su salario se basa en un sueldo base más un plus por antigüedad (escalonado a partir de los 10 años).
    * **Empleado por Horas:** Su remuneración es el resultado directo de las horas trabajadas multiplicadas por una tarifa fija.
* **Polimorfismo:** Utiliza el método abstracto `calcularSalario()` para que cada subclase proporcione su propia implementación específica de la lógica de negocio.
* **Interacción Dinámica:** El sistema solicita los datos necesarios según el tipo de contrato para realizar los cálculos en tiempo real.

## 🛠️ Estructura técnica
El proyecto demuestra el uso de pilares fundamentales de la Programación Orientada a Objetos:
* **`abstract class`**: Define la estructura común y obliga a las subclases a implementar métodos críticos.
* **Palabra clave `super`**: Utilizada en los constructores de las subclases para invocar y reutilizar la lógica de la clase padre.
* **Anotación `@Override`**: Indica explícitamente que se está sobrescribiendo un método de la jerarquía superior, mejorando la legibilidad y seguridad del código.
* **Reutilización de Código:** Centraliza atributos comunes (como el nombre) en la clase superior para evitar redundancias.