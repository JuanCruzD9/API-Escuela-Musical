# Proyecto-API-Rest
## Descripción
Proyecto API REST sobre un sistema de gestión de una escuela de música. La escuela tiene dos tipos de usuarios: profesores y estudiantes, los cuales dictan y atienden clases respectivamente. Estas clases pueden ser tanto de piano como de guitarra, avanzadas o para principiantes, y tienen una duración fija (de una hora) y un cupo. Administrar la creación, confirmar la asistencia y modificar los datos son algunas de las aplicaciones que esta API tiene.
## Tecnologías utilizadas
- Java 21  
- Spring Boot  
- PostgreSQL  
- JPA / Hibernate  
- Maven  
## Arquitectura
El proyecto sigue una arquitectura en capas:  
controller/  
service/  
repository/  
domain/  
## Modelo de dominio
#### Entidades:  
- Usuario  
- Estudiante  
- Profesor  
- Clase    
#### Relaciones:  
- Un estudiante puede inscribirse a múltiples cursos,  
- Un profesor puede dar múltiples clases,  
## Endpoints principales
#### Estudiantes:  
- GET /estudiantes
- POST /estudiantes
- DELETE /estudiantes/{id}
- PATCH /estudiantes/{id}  
#### Profesores:
- GET /profesores
- POST /eprofesores
- DELETE /profesores/{id}
- PATCH /profesores/{id}
#### Clases:
- GET     /clases
- GET     /clases/{estudianteId}
- POST    /clases
- PATCH   /clases/{id}
- DELETE  /clases/{id}
#### Inscripciones:
- POST    /clases/{claseId}/inscribir/{estudianteId}  
- DELETE  /clases/{claseId}/desinscribir/{estudianteId}
## Mejoras futuras
- Implementar seguridad con JWT
- Utilizar DTOs para no exponer identidades directamente.
