package com.cursos.api_cursos.service;

import com.cursos.api_cursos.entity.Estudiante;
import com.cursos.api_cursos.repository.EstudianteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EstudianteService {
    
    private final EstudianteRepository estudianteRepository;
    
    public List<Estudiante> listarTodos() {
        return estudianteRepository.findAll();
    }
    
    public Optional<Estudiante> buscarPorId(Long id) {
        return estudianteRepository.findById(id);
    }
    
    public Optional<Estudiante> buscarPorMatricula(String matricula) {
        return estudianteRepository.findByMatricula(matricula);
    }
    
    public Estudiante guardar(Estudiante estudiante) {
        if (estudianteRepository.existsByMatricula(estudiante.getMatricula())) {
            throw new RuntimeException("Ya existe un estudiante con la matrícula: " + estudiante.getMatricula());
        }
        return estudianteRepository.save(estudiante);
    }
    
    public Estudiante actualizar(Long id, Estudiante estudianteActualizado) {
        return estudianteRepository.findById(id)
            .map(estudiante -> {
                // Verificar si la matrícula ya existe en otro estudiante
                if (!estudiante.getMatricula().equals(estudianteActualizado.getMatricula()) && 
                    estudianteRepository.existsByMatricula(estudianteActualizado.getMatricula())) {
                    throw new RuntimeException("Ya existe un estudiante con la matrícula: " + estudianteActualizado.getMatricula());
                }
                
                estudiante.setNombre(estudianteActualizado.getNombre());
                estudiante.setMatricula(estudianteActualizado.getMatricula());
                return estudianteRepository.save(estudiante);
            })
            .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
    }
    
    public void eliminar(Long id) {
        if (!estudianteRepository.existsById(id)) {
            throw new RuntimeException("Estudiante no encontrado con ID: " + id);
        }
        estudianteRepository.deleteById(id);
    }
}
