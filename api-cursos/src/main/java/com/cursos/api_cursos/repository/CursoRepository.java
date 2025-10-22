package com.cursos.api_cursos.repository;

import com.cursos.api_cursos.entity.Curso;
import com.cursos.api_cursos.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    
    List<Curso> findByProfesorId(Long profesorId);
    
    @Query("SELECT c FROM Curso c JOIN c.estudiantes e WHERE e.id = :estudianteId")
    List<Curso> findCursosByEstudianteId(@Param("estudianteId") Long estudianteId);
    
    @Query("SELECT c FROM Curso c JOIN c.estudiantes e WHERE e.matricula = :matricula")
    List<Curso> findCursosByEstudianteMatricula(@Param("matricula") String matricula);
    
    boolean existsByNombre(String nombre);
}
