package com.cursos.api_cursos.repository;

import com.cursos.api_cursos.entity.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
    
    Optional<Profesor> findByEmail(String email);
    
    boolean existsByEmail(String email);
}
