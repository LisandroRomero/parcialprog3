package com.cursos.api_cursos.service;

import com.cursos.api_cursos.entity.Profesor;
import com.cursos.api_cursos.repository.ProfesorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProfesorService {
    
    private final ProfesorRepository profesorRepository;
    
    public List<Profesor> listarTodos() {
        return profesorRepository.findAll();
    }
    
    public Optional<Profesor> buscarPorId(Long id) {
        return profesorRepository.findById(id);
    }
    
    public Optional<Profesor> buscarPorEmail(String email) {
        return profesorRepository.findByEmail(email);
    }
    
    public Profesor guardar(Profesor profesor) {
        if (profesorRepository.existsByEmail(profesor.getEmail())) {
            throw new RuntimeException("Ya existe un profesor con el email: " + profesor.getEmail());
        }
        return profesorRepository.save(profesor);
    }
    
    public Profesor actualizar(Long id, Profesor profesorActualizado) {
        return profesorRepository.findById(id)
            .map(profesor -> {
                // Verificar si el email ya existe en otro profesor
                if (!profesor.getEmail().equals(profesorActualizado.getEmail()) && 
                    profesorRepository.existsByEmail(profesorActualizado.getEmail())) {
                    throw new RuntimeException("Ya existe un profesor con el email: " + profesorActualizado.getEmail());
                }
                
                profesor.setNombre(profesorActualizado.getNombre());
                profesor.setEmail(profesorActualizado.getEmail());
                return profesorRepository.save(profesor);
            })
            .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + id));
    }
    
    public void eliminar(Long id) {
        if (!profesorRepository.existsById(id)) {
            throw new RuntimeException("Profesor no encontrado con ID: " + id);
        }
        profesorRepository.deleteById(id);
    }
}
