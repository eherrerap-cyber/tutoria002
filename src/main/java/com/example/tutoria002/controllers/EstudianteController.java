
package com.example.tutoria002.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.tutoria002.models.estudiantes.Estudiante;
import com.example.tutoria002.services.EstudianteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/estudiante")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    // Crear estudiante
    @PostMapping
    public ResponseEntity<Estudiante> crear(
            @Valid @RequestBody Estudiante estudiante) {

        Estudiante nuevo = estudianteService.crear(estudiante);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // Listar todos los estudiantes
    @GetMapping
    public ResponseEntity<List<Estudiante>> listar() {
        return ResponseEntity.ok(estudianteService.listar());
    }

    // Actualizar estudiante
    @PutMapping
    public ResponseEntity<Estudiante> actualizar(
            @RequestParam Long id,
            @Valid @RequestBody Estudiante estudiante) {

        Estudiante actualizado =
                estudianteService.actualizar(id, estudiante);

        return ResponseEntity.ok(actualizado);
    }

    // Eliminar estudiante
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        estudianteService.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}
