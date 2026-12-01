# Estudio de Java

Repositorio personal para aprender Java desde cero: fundamentos, Programación Orientada a Objetos (POO) y, más adelante, los cursos de TodoCode.

## Estructura

| Carpeta | Contenido |
|---|---|
| [`01-fundamentos-poo/`](01-fundamentos-poo/) | Plan de estudio, teoría y ejercicios de fundamentos y POO |
| [`02-instalacion/`](02-instalacion/) | Instalación de Java y del editor en macOS y Arch Linux |
| [`03-todocode/`](03-todocode/) | Cursos y ejercicios de TodoCode (cuando se compren) |

## Ruta de 6 meses

Meta: conseguir trabajo como desarrollador Java backend con enfoque en seguridad.

| Mes | Foco | Entregable |
|---|---|---|
| Diciembre 2026 | Fundamentos y POO (Java 21: `var`, `record`, `switch` con flechas, text blocks) | Ejercicios de `01-fundamentos-poo/` y proyecto de biblioteca en consola |
| Enero 2027 | Colecciones, excepciones, streams y lambdas, Git, SQL básico | Proyecto en consola con persistencia en archivos o base de datos |
| Febrero 2027 | Spring Boot: API REST, Spring Data JPA, PostgreSQL | API CRUD documentada |
| Marzo 2027 | Spring Security, JWT, OWASP Top 10 aplicado a APIs | API con autenticación y autorización por roles |
| Abril 2027 | Testing (JUnit 5, Mockito), Docker | API anterior con tests y `docker compose` |
| Mayo – Junio 2027 | Portafolio y búsqueda de empleo | 2 proyectos publicados en GitHub con README, postulaciones semanales |

## Horario de estudio

Todos los días, **08:00 – 10:00**:

| Hora | Actividad |
|---|---|
| 08:00 – 08:20 | Repaso del día anterior (releer el código propio, sin mirar soluciones) |
| 08:20 – 09:00 | Concepto nuevo (teoría + ejemplo del tema) |
| 09:00 – 09:45 | Ejercicios del día: escribirlos a mano, compilar, romperlos y arreglarlos |
| 09:45 – 10:00 | Commit + anotar dudas en el `README.md` de la semana |

## Cómo ejecutar un ejercicio

Desde Java 11 se puede ejecutar un archivo directamente, sin IDE y sin generar `.class`:

```bash
java 01-fundamentos-poo/semana-01-bases/E01Variables.java
```

## Reglas del repositorio

- Solo se suben archivos `.java` y notas `.md` (lo garantiza el `.gitignore`).
- Nada de carpetas `.idea/`, `.vscode/`, `out/`, `target/` ni `.class`.
- Un commit por sesión de estudio, con mensaje convencional, por ejemplo: `feat(poo): add encapsulation exercises`.
