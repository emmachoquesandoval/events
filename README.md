# Campus Events API

API backend para gestionar eventos de un campus, sus participantes y las inscripciones. El proyecto está desarrollado con Java, Spring Boot y Spring Data JPA; los requisitos completos están en [Tasca.md](Tasca.md).

## Estado actual

La aplicación ya tiene recursos REST, servicios, repositorios, entidades, DTO y mappers. El CRUD de eventos está expuesto bajo `/api/v1/events`. El resto de la API está parcialmente implementado: las rutas de actualización y borrado de participantes tienen un prefijo duplicado, las rutas de inscripciones no coinciden completamente con los requisitos y el filtro de eventos por estado todavía no está implementado. Tampoco están completas las validaciones.

La tarea pide Spring Boot 3, pero `pom.xml` actualmente declara Spring Boot 4.2.0 y Java 21. Revisa esta diferencia antes de la entrega.

## Tecnologías y arquitectura

- Java 21 y Spring Boot 4.2.0.
- Maven Wrapper para compilar, probar y ejecutar.
- Spring Data JPA con H2 en memoria para desarrollo y configuración de PostgreSQL en el perfil `prod`.
- DTO y MapStruct para transferir datos entre la API y las entidades.

### Arquitectura actual

 ```mermaid
 flowchart LR
     C[Cliente: curl o IntelliJ HTTP Client] --> R[Recursos REST]
     R --> S[Servicios]
     R <--> DTO[DTO]
     S <--> M[MapStruct]
     M <--> E[Entidades JPA]
     S --> Repo[Repositorios Spring Data JPA]
     Repo --> E
     E --> DS[Datasource según perfil]
     DS --> H2[(H2: perfil dev)]
     DS --> PG[(PostgreSQL: perfil prod)]
 ```

### Modelo de datos

 ```mermaid
 erDiagram
     EVENT ||--o{ REGISTRATION : "tiene"
     PARTICIPANT ||--o{ REGISTRATION : "realiza"
 
     EVENT {
         Long id
         String title
         String description
         String location
         LocalDateTime startDateTime
         LocalDateTime endDateTime
         EventStatus status
     }
     PARTICIPANT {
         Long id
         String name
         String email
     }
     REGISTRATION {
         Long id
         LocalDate registrationDate
         RegistrationStatus status
         Long event_id
         Long participant_id
     }
 ```

Las relaciones con `Registration` representan las claves foráneas que existen en esa entidad. La relación inversa de `Participant` requiere revisión: actualmente está declarada como una relación consigo misma, no como una colección de inscripciones.

## Compilar y ejecutar

Requisitos: JDK 21 y conexión a Internet para descargar Maven y las dependencias en la primera ejecución. Ejecuta desde la raíz del proyecto:

 ```bash
 ./mvnw clean package
 ./mvnw spring-boot:run
 ```

La aplicación queda disponible en `http://localhost:8080`. Para ejecutar solo las pruebas:

 ```bash
 ./mvnw test
 ```

En Windows, usa `mvnw.cmd` en lugar de `./mvnw`.

## Base de datos de desarrollo

El perfil `dev` está activo por defecto y utiliza H2 en memoria. Los datos iniciales se cargan desde `src/main/resources/data.sql` y se pierden al detener la aplicación. La consola H2 está en [http://localhost:8080/h2-console](http://localhost:8080/h2-console):

| Campo | Valor |
 |---|---|
| JDBC URL | `jdbc:h2:mem:testdb` |
| Usuario | `emma` |
| Contraseña | `http` |

Estos datos son solo para desarrollo. La conexión de producción con PostgreSQL está definida en el perfil `prod` y debe verificarse en el entorno de despliegue.

## Ejemplos de uso

Los siguientes ejemplos usan el CRUD de eventos, que sí está expuesto actualmente. Para listar los eventos:

 ```bash
 curl -i http://localhost:8080/api/v1/events
 ```

Para crear un evento:

 ```bash
 curl -i -X POST http://localhost:8080/api/v1/events \
   -H 'Content-Type: application/json' \
   -d '{
     "title": "Taller de Spring",
     "description": "Introducción a Spring Boot",
     "location": "Aula 201",
     "startDateTime": "2027-06-10T10:00:00",
     "endDateTime": "2027-06-10T12:00:00",
     "status": "PLANNED"
   }'
 ```

También puedes probar peticiones desde `events.http` con el cliente HTTP integrado en IntelliJ IDEA (HTTP Client); no es necesario usar Postman. Las rutas de participantes, inscripciones y el filtro por estado no deben considerarse funcionales hasta completar su implementación.

Consulta [Tasca.md](Tasca.md) para ver todos los endpoints y requisitos solicitados.
 