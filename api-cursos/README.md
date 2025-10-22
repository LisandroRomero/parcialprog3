# API REST de Cursos con Spring Boot

Esta es una API REST completa desarrollada con Spring Boot que permite gestionar cursos, profesores y estudiantes en un sistema educativo.

## Características Principales

### Entidades
- **Profesor**: contiene los datos básicos del docente (id, nombre, email)
- **Estudiante**: contiene los datos del alumno (id, nombre, matrícula)
- **Curso**: contiene el nombre del curso, un profesor asociado y una lista de estudiantes

### Relaciones JPA
- Un Profesor puede tener varios Cursos (relación @OneToMany desde Profesor, @ManyToOne desde Curso)
- Un Curso puede tener varios Estudiantes, y un Estudiante puede pertenecer a varios Cursos (relación @ManyToMany)

## Endpoints Disponibles

### Profesores
- `GET /api/profesores` - Listar todos los profesores
- `GET /api/profesores/{id}` - Buscar profesor por ID
- `GET /api/profesores/email/{email}` - Buscar profesor por email
- `POST /api/profesores` - Crear nuevo profesor
- `PUT /api/profesores/{id}` - Actualizar profesor
- `DELETE /api/profesores/{id}` - Eliminar profesor

### Estudiantes
- `GET /api/estudiantes` - Listar todos los estudiantes
- `GET /api/estudiantes/{id}` - Buscar estudiante por ID
- `GET /api/estudiantes/matricula/{matricula}` - Buscar estudiante por matrícula
- `POST /api/estudiantes` - Crear nuevo estudiante
- `PUT /api/estudiantes/{id}` - Actualizar estudiante
- `DELETE /api/estudiantes/{id}` - Eliminar estudiante

### Cursos
- `GET /api/cursos` - Listar todos los cursos
- `GET /api/cursos/{id}` - Buscar curso por ID
- `GET /api/cursos/profesor/{profesorId}` - Buscar cursos de un profesor
- `GET /api/cursos/estudiante/{estudianteId}` - **Buscar cursos en los que está un estudiante**
- `GET /api/cursos/estudiante/matricula/{matricula}` - **Buscar cursos por matrícula de estudiante**
- `POST /api/cursos` - **Crear nuevo curso con su profesor**
- `POST /api/cursos/{cursoId}/estudiantes/{estudianteId}` - **Asignar estudiante a un curso**
- `DELETE /api/cursos/{cursoId}/estudiantes/{estudianteId}` - Desasignar estudiante de un curso
- `PUT /api/cursos/{id}` - Actualizar curso
- `DELETE /api/cursos/{id}` - Eliminar curso

## Tecnologías Utilizadas

- **Spring Boot 3.5.6** - Framework principal
- **Spring Data JPA** - Persistencia de datos
- **Spring Web** - API REST
- **H2 Database** - Base de datos en memoria para desarrollo
- **MySQL Connector** - Soporte para MySQL en producción
- **Lombok** - Reducir código boilerplate
- **Hibernate** - ORM

## Configuración de Base de Datos

### Desarrollo (H2)
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

### Producción
Configurar MySQL cambiando las propiedades en `application.properties`

## Datos de Prueba

La aplicación incluye un `DataInitializer` que carga automáticamente:
- 3 Profesores
- 5 Estudiantes  
- 4 Cursos con estudiantes asignados

## Ejemplos de Uso

### Crear un nuevo curso
```bash
curl -X POST http://localhost:8080/api/cursos \
  -H "Content-Type: application/json" \
  -d '{"nombre": "Arquitectura de Software", "profesorId": 2}'
```

### Asignar estudiante a curso
```bash
curl -X POST http://localhost:8080/api/cursos/1/estudiantes/3
```

### Buscar cursos de un estudiante
```bash
curl http://localhost:8080/api/cursos/estudiante/1
```

### Buscar cursos por matrícula
```bash
curl http://localhost:8080/api/cursos/estudiante/matricula/EST001
```

## Ejecución

```bash
mvn spring-boot:run
```

La aplicación estará disponible en `http://localhost:8080`

## Consola H2

Para acceder a la base de datos H2: `http://localhost:8080/h2-console`

- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (vacío)

## Validaciones

- Emails de profesores deben ser únicos
- Matrículas de estudiantes deben ser únicas
- Los nombres de cursos deben ser únicos
- Validación de existencia de entidades en las relaciones

## Arquitectura

```
src/main/java/com/cursos/api_cursos/
├── entity/          # Entidades JPA
├── repository/      # Repositorios Spring Data
├── service/         # Lógica de negocio
├── controller/      # Controladores REST
└── config/          # Configuración e inicialización
```

Esta API REST cumple con todos los requerimientos especificados y está lista para usar en un entorno de desarrollo o producción.
