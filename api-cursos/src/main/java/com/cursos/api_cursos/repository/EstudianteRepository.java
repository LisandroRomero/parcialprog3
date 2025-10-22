package com.cursos.api_cursos.repository;

import com.cursos.api_cursos.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    
    Optional<Estudiante> findByMatricula(String matricula);
    
    boolean existsByMatricula(String matricula);
}
