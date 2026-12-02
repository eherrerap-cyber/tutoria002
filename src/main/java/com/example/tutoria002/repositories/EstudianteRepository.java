package com.example.tutoria002.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.tutoria002.models.estudiantes.Estudiante;

@Repository
public interface EstudianteRepository
        extends JpaRepository<Estudiante, Long> {

    // Buscar un estudiante por su documento
    Optional<Estudiante> findByDocumento(String documento);

    // Verificar si un documento ya existe
    boolean existsByDocumento(String documento);
}