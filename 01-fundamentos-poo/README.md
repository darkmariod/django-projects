# 01 · Fundamentos y Programación Orientada a Objetos

Plan de 6 semanas, sesiones de 08:00 a 10:00. Cada semana tiene su carpeta con ejemplos resueltos (`E01…`) y ejercicios propuestos (`P01…`) que se resuelven a mano.

> Regla de oro: primero entender el concepto, después escribir el código. No copiar soluciones.

## Semana 1 · Bases del lenguaje — `semana-01-bases/`

- Estructura de un programa: `class`, `main`, `System.out.println`
- Variables y tipos primitivos: `int`, `double`, `boolean`, `char`, `long`
- `String` y concatenación, `var`
- Operadores aritméticos, lógicos y de comparación
- Condicionales: `if / else`, `switch`
- Bucles: `for`, `while`, `do-while`
- Entrada por teclado con `Scanner`

**Ejercicios propuestos**
- [ ] P01 · Pedir dos números y mostrar suma, resta, multiplicación y división.
- [ ] P02 · Decir si un número es par o impar.
- [ ] P03 · Imprimir la tabla de multiplicar de un número (con `for`).
- [ ] P04 · Calcular el promedio de 5 notas y decir si aprueba (>= 7).
- [ ] P05 · Menú en consola con `switch` y `do-while` (calculadora).

## Semana 2 · Métodos y arreglos — `semana-02-metodos-arreglos/`

- Declaración de métodos, parámetros y retorno
- Métodos `static` vs. de instancia (se introduce, se profundiza en semana 3)
- Sobrecarga de métodos
- Arreglos `int[]`, recorrido con `for` y `for-each`
- Matrices básicas

**Ejercicios propuestos**
- [ ] P01 · Método `esPrimo(int n)`.
- [ ] P02 · Mayor y menor de un arreglo.
- [ ] P03 · Invertir un arreglo sin usar otro arreglo.
- [ ] P04 · Contar vocales de un `String`.

## Semana 3 · Clases y objetos — `semana-03-clases-objetos/`

- ¿Qué es una clase? ¿Qué es un objeto? (plano vs. casa construida)
- Atributos y métodos
- Constructores y sobrecarga de constructores
- La palabra `this`
- **Encapsulamiento**: `private`, getters y setters, validaciones
- `toString()`

**Ejercicios propuestos**
- [ ] P01 · Clase `Libro` (título, autor, páginas) con constructor y `toString()`.
- [ ] P02 · Clase `CuentaBancaria` con `depositar` y `retirar` (no permitir saldo negativo).
- [ ] P03 · Clase `Rectangulo` con `area()` y `perimetro()`.

## Semana 4 · Herencia y polimorfismo — `semana-04-herencia-polimorfismo/`

- Herencia con `extends`, `super`
- Sobrescritura con `@Override`
- Polimorfismo: referencia del padre, objeto del hijo
- Clases `abstract`
- `interface` e `implements`
- Modificadores de acceso: `public`, `protected`, `private`, por defecto

**Ejercicios propuestos**
- [ ] P01 · `Animal` → `Perro`, `Gato` con `hacerSonido()`.
- [ ] P02 · Clase abstracta `Figura` con `Circulo` y `Cuadrado`; lista de figuras y suma de áreas.
- [ ] P03 · Interfaz `Pagable` implementada por `Empleado` y `Factura`.

## Semana 5 · Colecciones y excepciones — `semana-05-colecciones-excepciones/`

- `ArrayList`, `HashMap`, `HashSet`
- `try / catch / finally`, `throw`, excepciones propias
- `enum` y `record`

**Ejercicios propuestos**
- [ ] P01 · Agenda de contactos con `HashMap<String, String>`.
- [ ] P02 · Lista de tareas con `ArrayList` (agregar, listar, eliminar).
- [ ] P03 · `SaldoInsuficienteException` para la `CuentaBancaria` de la semana 3.

## Semana 6 · Proyecto integrador — `semana-06-proyecto/`

Sistema de biblioteca en consola: `Libro`, `Socio`, `Prestamo`, `Biblioteca`. Debe usar encapsulamiento, herencia o interfaces, colecciones y excepciones.

## Dudas de la semana

Anotar aquí lo que no quede claro para repasarlo a las 08:00 del día siguiente.
