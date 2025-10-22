package com.cursos.api_cursos.config;

import com.cursos.api_cursos.entity.Curso;
import com.cursos.api_cursos.entity.Estudiante;
import com.cursos.api_cursos.entity.Profesor;
import com.cursos.api_cursos.repository.CursoRepository;
import com.cursos.api_cursos.repository.EstudianteRepository;
import com.cursos.api_cursos.repository.ProfesorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final ProfesorRepository profesorRepository;
    private final EstudianteRepository estudianteRepository;
    private final CursoRepository cursoRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Crear profesores
        Profesor profesor1 = new Profesor("Dr. Juan Pérez", "juan.perez@universidad.edu");
        Profesor profesor2 = new Profesor("Dra. María García", "maria.garcia@universidad.edu");
        Profesor profesor3 = new Profesor("Dr. Carlos López", "carlos.lopez@universidad.edu");
        
        profesorRepository.save(profesor1);
        profesorRepository.save(profesor2);
        profesorRepository.save(profesor3);
        
        // Crear estudiantes
        Estudiante estudiante1 = new Estudiante("Ana Martínez", "EST001");
        Estudiante estudiante2 = new Estudiante("Luis Rodríguez", "EST002");
        Estudiante estudiante3 = new Estudiante("Carmen Silva", "EST003");
        Estudiante estudiante4 = new Estudiante("Pedro González", "EST004");
        Estudiante estudiante5 = new Estudiante("Laura Fernández", "EST005");
        
        estudianteRepository.save(estudiante1);
        estudianteRepository.save(estudiante2);
        estudianteRepository.save(estudiante3);
        estudianteRepository.save(estudiante4);
        estudianteRepository.save(estudiante5);
        
        // Crear cursos
        Curso curso1 = new Curso("Programación Java", profesor1);
        Curso curso2 = new Curso("Base de Datos", profesor2);
        Curso curso3 = new Curso("Desarrollo Web", profesor3);
        Curso curso4 = new Curso("Algoritmos y Estructuras de Datos", profesor1);
        
        // Guardar cursos primero
        curso1 = cursoRepository.save(curso1);
        curso2 = cursoRepository.save(curso2);
        curso3 = cursoRepository.save(curso3);
        curso4 = cursoRepository.save(curso4);
        
        // Luego asignar estudiantes a cursos
        curso1.agregarEstudiante(estudiante1);
        curso1.agregarEstudiante(estudiante2);
        curso1.agregarEstudiante(estudiante3);
        
        curso2.agregarEstudiante(estudiante2);
        curso2.agregarEstudiante(estudiante3);
        curso2.agregarEstudiante(estudiante4);
        
        curso3.agregarEstudiante(estudiante1);
        curso3.agregarEstudiante(estudiante4);
        curso3.agregarEstudiante(estudiante5);
        
        curso4.agregarEstudiante(estudiante1);
        curso4.agregarEstudiante(estudiante5);
        
        // Guardar cursos con estudiantes asignados
        cursoRepository.save(curso1);
        cursoRepository.save(curso2);
        cursoRepository.save(curso3);
        cursoRepository.save(curso4);
        
        System.out.println("Datos de prueba inicializados correctamente:");
        System.out.println("- 3 Profesores creados");
        System.out.println("- 5 Estudiantes creados");
        System.out.println("- 4 Cursos creados con estudiantes asignados");
    }
}
