# API REST de Tareas - Spring Boot

Proyecto pequeño de práctica de DAM: una **API REST CRUD de tareas** con Spring Boot 3 y Java 21, con los datos guardados en memoria.

Practica:

- Controladores REST con `@RestController`
- Validación de entrada con Bean Validation (`@NotBlank`, `@Valid`)
- Respuestas HTTP correctas (`201 Created`, `204 No Content`, `404 Not Found`)
- Records como DTO de entrada y salida

## Endpoints

| Método | Ruta          | Descripción            |
|--------|---------------|------------------------|
| GET    | `/tareas`     | Listar todas           |
| GET    | `/tareas/{id}`| Obtener una por id     |
| POST   | `/tareas`     | Crear una tarea        |
| PUT    | `/tareas/{id}`| Actualizar una tarea   |
| DELETE | `/tareas/{id}`| Borrar una tarea       |

Ejemplo de creación:

```bash
curl -X POST http://localhost:8080/tareas \
  -H "Content-Type: application/json" \
  -d '{"titulo": "Estudiar Sistemas Informáticos", "completada": false}'
```

## Cómo ejecutarlo

Requiere JDK 21 y Maven.

```bash
mvn spring-boot:run
```

## Tecnologías

- Java 21
- Spring Boot 3 (Web, Validation)
- Maven
