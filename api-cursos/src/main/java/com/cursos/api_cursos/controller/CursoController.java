package com.cursos.api_cursos.controller;

import com.cursos.api_cursos.entity.Curso;
import com.cursos.api_cursos.service.CursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cursos")
@RequiredArgsConstructor
public class CursoController {
    
    private final CursoService cursoService;
    
    @GetMapping
    public ResponseEntity<List<Curso>> listarTodos() {
        List<Curso> cursos = cursoService.listarTodos();
        return ResponseEntity.ok(cursos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Curso> buscarPorId(@PathVariable Long id) {
        return cursoService.buscarPorId(id)
            .map(curso -> ResponseEntity.ok(curso))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/profesor/{profesorId}")
    public ResponseEntity<List<Curso>> buscarPorProfesor(@PathVariable Long profesorId) {
        List<Curso> cursos = cursoService.buscarPorProfesorId(profesorId);
        return ResponseEntity.ok(cursos);
    }
    
    @GetMapping("/estudiante/{estudianteId}")
    public ResponseEntity<List<Curso>> buscarCursosDeEstudiante(@PathVariable Long estudianteId) {
        List<Curso> cursos = cursoService.buscarCursosDeEstudiante(estudianteId);
        return ResponseEntity.ok(cursos);
    }
    
    @GetMapping("/estudiante/matricula/{matricula}")
    public ResponseEntity<List<Curso>> buscarCursosDeEstudiantePorMatricula(@PathVariable String matricula) {
        List<Curso> cursos = cursoService.buscarCursosDeEstudiantePorMatricula(matricula);
        return ResponseEntity.ok(cursos);
    }
    
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Map<String, Object> request) {
        try {
            String nombreCurso = (String) request.get("nombre");
            Long profesorId = Long.valueOf(request.get("profesorId").toString());
            
            if (nombreCurso == null || profesorId == null) {
                return ResponseEntity.badRequest().body("El nombre del curso y el ID del profesor son requeridos");
            }
            
            Curso cursoCreado = cursoService.crear(nombreCurso, profesorId);
            return ResponseEntity.status(HttpStatus.CREATED).body(cursoCreado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/{cursoId}/estudiantes/{estudianteId}")
    public ResponseEntity<?> asignarEstudiante(@PathVariable Long cursoId, @PathVariable Long estudianteId) {
        try {
            Curso curso = cursoService.asignarEstudiante(cursoId, estudianteId);
            return ResponseEntity.ok(curso);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{cursoId}/estudiantes/{estudianteId}")
    public ResponseEntity<?> desasignarEstudiante(@PathVariable Long cursoId, @PathVariable Long estudianteId) {
        try {
            Curso curso = cursoService.desasignarEstudiante(cursoId, estudianteId);
            return ResponseEntity.ok(curso);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Curso curso) {
        try {
            Curso cursoActualizado = cursoService.actualizar(id, curso);
            return ResponseEntity.ok(cursoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            cursoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
