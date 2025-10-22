package com.cursos.api_cursos.controller;

import com.cursos.api_cursos.entity.Profesor;
import com.cursos.api_cursos.service.ProfesorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profesores")
@RequiredArgsConstructor
public class ProfesorController {
    
    private final ProfesorService profesorService;
    
    @GetMapping
    public ResponseEntity<List<Profesor>> listarTodos() {
        List<Profesor> profesores = profesorService.listarTodos();
        return ResponseEntity.ok(profesores);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Profesor> buscarPorId(@PathVariable Long id) {
        return profesorService.buscarPorId(id)
            .map(profesor -> ResponseEntity.ok(profesor))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<Profesor> buscarPorEmail(@PathVariable String email) {
        return profesorService.buscarPorEmail(email)
            .map(profesor -> ResponseEntity.ok(profesor))
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Profesor profesor) {
        try {
            Profesor profesorCreado = profesorService.guardar(profesor);
            return ResponseEntity.status(HttpStatus.CREATED).body(profesorCreado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Profesor profesor) {
        try {
            Profesor profesorActualizado = profesorService.actualizar(id, profesor);
            return ResponseEntity.ok(profesorActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            profesorService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
