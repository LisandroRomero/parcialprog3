package com.cursos.api_cursos.service;

import com.cursos.api_cursos.entity.Curso;
import com.cursos.api_cursos.entity.Estudiante;
import com.cursos.api_cursos.entity.Profesor;
import com.cursos.api_cursos.repository.CursoRepository;
import com.cursos.api_cursos.repository.EstudianteRepository;
import com.cursos.api_cursos.repository.ProfesorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CursoService {
    
    private final CursoRepository cursoRepository;
    private final ProfesorRepository profesorRepository;
    private final EstudianteRepository estudianteRepository;
    
    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }
    
    public Optional<Curso> buscarPorId(Long id) {
        return cursoRepository.findById(id);
    }
    
    public List<Curso> buscarPorProfesorId(Long profesorId) {
        return cursoRepository.findByProfesorId(profesorId);
    }
    
    public List<Curso> buscarCursosDeEstudiante(Long estudianteId) {
        return cursoRepository.findCursosByEstudianteId(estudianteId);
    }
    
    public List<Curso> buscarCursosDeEstudiantePorMatricula(String matricula) {
        return cursoRepository.findCursosByEstudianteMatricula(matricula);
    }
    
    @Transactional
    public Curso crear(String nombreCurso, Long profesorId) {
        if (cursoRepository.existsByNombre(nombreCurso)) {
            throw new RuntimeException("Ya existe un curso con el nombre: " + nombreCurso);
        }
        
        Profesor profesor = profesorRepository.findById(profesorId)
            .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + profesorId));
        
        Curso curso = new Curso(nombreCurso, profesor);
        return cursoRepository.save(curso);
    }
    
    @Transactional
    public Curso asignarEstudiante(Long cursoId, Long estudianteId) {
        Curso curso = cursoRepository.findById(cursoId)
            .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + cursoId));
        
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
            .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + estudianteId));
        
        if (curso.getEstudiantes().contains(estudiante)) {
            throw new RuntimeException("El estudiante ya está asignado a este curso");
        }
        
        curso.agregarEstudiante(estudiante);
        return cursoRepository.save(curso);
    }
    
    @Transactional
    public Curso desasignarEstudiante(Long cursoId, Long estudianteId) {
        Curso curso = cursoRepository.findById(cursoId)
            .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + cursoId));
        
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
            .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + estudianteId));
        
        if (!curso.getEstudiantes().contains(estudiante)) {
            throw new RuntimeException("El estudiante no está asignado a este curso");
        }
        
        curso.removerEstudiante(estudiante);
        return cursoRepository.save(curso);
    }
    
    public Curso actualizar(Long id, Curso cursoActualizado) {
        return cursoRepository.findById(id)
            .map(curso -> {
                // Verificar si el nombre ya existe en otro curso
                if (!curso.getNombre().equals(cursoActualizado.getNombre()) && 
                    cursoRepository.existsByNombre(cursoActualizado.getNombre())) {
                    throw new RuntimeException("Ya existe un curso con el nombre: " + cursoActualizado.getNombre());
                }
                
                curso.setNombre(cursoActualizado.getNombre());
                // Note: No se actualiza el profesor desde aquí por simplicidad
                return cursoRepository.save(curso);
            })
            .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + id));
    }
    
    public void eliminar(Long id) {
        if (!cursoRepository.existsById(id)) {
            throw new RuntimeException("Curso no encontrado con ID: " + id);
        }
        cursoRepository.deleteById(id);
    }
}
