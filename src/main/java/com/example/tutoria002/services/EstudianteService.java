
package com.example.tutoria002.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.tutoria002.models.estudiantes.Estudiante;
import com.example.tutoria002.repositories.EstudianteRepository;
import com.example.tutoria002.exceptions.DocumentoDuplicadoException;
import com.example.tutoria002.exceptions.EstudianteNoEncontradoException;

@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    // Crear estudiante
    public Estudiante crear(Estudiante estudiante) {

        if (estudianteRepository.existsByDocumento(estudiante.getDocumento())) {
            throw new DocumentoDuplicadoException(
                "Ya existe un estudiante con ese documento");
        }

        return estudianteRepository.save(estudiante);
    }

    // Listar todos los estudiantes
    public List<Estudiante> listar() {
        return estudianteRepository.findAll();
    }

    // Actualizar estudiante
    public Estudiante actualizar(Long id, Estudiante datos) {

        Estudiante estudiante = estudianteRepository.findById(id)
            .orElseThrow(() -> new EstudianteNoEncontradoException(
                "No existe un estudiante con el ID: " + id));

        estudianteRepository.findByDocumento(datos.getDocumento())
            .filter(otro -> !otro.getId().equals(id))
            .ifPresent(otro -> {
                throw new DocumentoDuplicadoException(
                    "El documento ya pertenece a otro estudiante");
            });

        estudiante.setDocumento(datos.getDocumento());
        estudiante.setNombres(datos.getNombres());
        estudiante.setApellidos(datos.getApellidos());
        estudiante.setCorreo(datos.getCorreo());
        estudiante.setTelefono(datos.getTelefono());

        return estudianteRepository.save(estudiante);
    }

    // Eliminar estudiante
    public void eliminar(Long id) {

        Estudiante estudiante = estudianteRepository.findById(id)
            .orElseThrow(() -> new EstudianteNoEncontradoException(
                "No existe un estudiante con el ID: " + id));

        estudianteRepository.delete(estudiante);
    }
}
