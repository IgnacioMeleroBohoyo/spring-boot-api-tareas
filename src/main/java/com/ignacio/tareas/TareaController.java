package com.ignacio.tareas;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * CRUD de tareas en memoria. Proyecto de práctica de DAM:
 * controladores REST, validación y códigos de estado HTTP.
 */
@RestController
@RequestMapping("/tareas")
public class TareaController {

    public record Tarea(long id, String titulo, boolean completada) {
    }

    public record TareaRequest(
            @NotBlank(message = "El título es obligatorio") String titulo,
            boolean completada) {
    }

    private final Map<Long, Tarea> tareas = new ConcurrentHashMap<>();
    private final AtomicLong siguienteId = new AtomicLong(1);

    @GetMapping
    public List<Tarea> listar() {
        return tareas.values().stream()
                .sorted(Comparator.comparingLong(Tarea::id))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtener(@PathVariable long id) {
        Tarea tarea = tareas.get(id);
        return tarea == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(tarea);
    }

    @PostMapping
    public ResponseEntity<Tarea> crear(@Valid @RequestBody TareaRequest request) {
        long id = siguienteId.getAndIncrement();
        Tarea tarea = new Tarea(id, request.titulo().trim(), request.completada());
        tareas.put(id, tarea);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarea);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizar(@PathVariable long id,
                                            @Valid @RequestBody TareaRequest request) {
        if (!tareas.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        Tarea actualizada = new Tarea(id, request.titulo().trim(), request.completada());
        tareas.put(id, actualizada);
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable long id) {
        return tareas.remove(id) == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.noContent().build();
    }
}
