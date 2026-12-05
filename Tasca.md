# Tarea de evaluación

## Requisitos de finalización

- **Apertura:** martes, 1 de diciembre de 2026, 19:35.
- **Vencimiento:** jueves, 17 de diciembre de 2026, 23:59.
- **Proyecto:** desarrollo de una API REST «Campus Events».
- **Módulo:** Programación Fullstack (parte backend).

## 1. Introducción y contexto

El proyecto consiste en desarrollar una API REST completa utilizando Spring Boot. La aplicación, «Campus Events API», gestionará actividades y eventos de un campus, como charlas, talleres, conciertos o actividades deportivas, indicando dónde se celebran y administrando las inscripciones de los participantes.

El objetivo principal es el diseño y la implementación del backend. Se valorarán especialmente una arquitectura de software robusta, un buen diseño del modelo de datos y la creación de endpoints REST coherentes y funcionales.

## 2. Objetivos de aprendizaje

- Diseñar e implementar un modelo de datos relacional con Spring Data JPA.
- Construir una API REST bien estructurada siguiendo las convenciones y buenas prácticas.
- Aplicar una arquitectura por capas o hexagonal, separando claramente las responsabilidades.
- Implementar la lógica de negocio en la capa de servicio.
- Utilizar objetos de transferencia de datos (DTO) para desacoplar el modelo de datos de la API.
- Utilizar Git durante todo el desarrollo.

## 3. Requisitos tecnológicos

- **Lenguaje:** Java 17 o superior.
- **Framework:** Spring Boot 3.
- **Persistencia:** Spring Data JPA (Hibernate).
- **Base de datos:** se recomienda H2 Database durante el desarrollo; la versión final debe poder conectarse a PostgreSQL.
- **Gestión de dependencias:** Maven o Gradle.
- **Control de versiones:** Git.

## 4. Modelo de datos

Se deben modelar e implementar las siguientes entidades JPA y sus relaciones.

### `Event` (evento)

- `id`: `Long` (clave primaria).
- `title`: `String` (título del evento).
- `description`: `String` (descripción del evento).
- `location`: `String` (lugar donde se celebra).
- `startDateTime`: `LocalDateTime` (fecha y hora de inicio).
- `endDateTime`: `LocalDateTime` (fecha y hora de finalización).
- `status`: `Enum` (valores posibles: `PLANNED`, `CANCELLED`, `COMPLETED`).
- Relación `OneToMany` con `Registration`: un evento puede tener muchas inscripciones.

### `Participant` (participante)

- `id`: `Long` (clave primaria).
- `name`: `String` (nombre completo).
- `email`: `String` (dirección de correo electrónico única).
- Relación `OneToMany` con `Registration`: un participante puede tener muchas inscripciones.

### `Registration` (inscripción)

- `id`: `Long` (clave primaria).
- `registrationDate`: `LocalDate` (fecha de inscripción).
- `status`: `Enum` (valores posibles: `REGISTERED`, `CANCELLED`, `ATTENDED`).
- Relación `ManyToOne` con `Event`.
- Relación `ManyToOne` con `Participant`.
- Un participante no puede tener más de una inscripción en el mismo evento.

## 5. Requisitos funcionales (endpoints de la API)

Los endpoints se deben organizar bajo el prefijo `/api/v1`.

### Endpoints básicos (CRUD)

- `GET /events`: devuelve una lista de todos los eventos.
- `GET /events/{id}`: devuelve los detalles de un evento específico.
- `POST /events`: crea un evento.
- `PUT /events/{id}`: actualiza un evento existente.
- `DELETE /events/{id}`: elimina un evento.
- Implementar operaciones CRUD similares para `Participant`.

### Gestión de inscripciones

- `GET /events/{eventId}/registrations`: devuelve las inscripciones de un evento.
- `POST /events/{eventId}/registrations`: inscribe a un participante en el evento.
- `PUT /registrations/{id}`: actualiza los datos o el estado de una inscripción.
- `DELETE /registrations/{id}`: elimina una inscripción.
- `GET /participants/{participantId}/events`: devuelve los eventos en los que está inscrito un participante.

### Endpoints avanzados (consultas)

- `GET /events?status=PLANNED`: permite filtrar los eventos por estado.

## 6. Requisitos no funcionales (calidad y arquitectura)

- **Arquitectura por capas o hexagonal:** la aplicación debe mantener una separación clara de responsabilidades.
- **Uso de DTO:** es obligatorio utilizarlos para las operaciones de creación (`POST`) y actualización (`PUT`). Se recomienda encarecidamente utilizarlos también en las respuestas (`GET`) para no exponer el modelo de datos interno.
- **Validación:** se deben validar los datos recibidos. Por ejemplo, el título y el lugar no pueden estar vacíos, el correo electrónico debe tener un formato válido y la fecha de finalización debe ser posterior a la de inicio.
- **Gestión de errores:** la API debe devolver códigos HTTP adecuados; por ejemplo, `404 Not Found` cuando un recurso no existe y `400 Bad Request` cuando los datos recibidos no son válidos.
- **Población de datos:** se recomienda crear un archivo `data.sql` en `src/main/resources` para insertar datos iniciales que faciliten las pruebas de la API.

## 7. Entrega

El proyecto debe entregarse mediante un enlace a un repositorio de GitHub. El repositorio debe contener el código fuente completo y un historial de commits coherente que refleje el progreso del desarrollo.

Se debe incluir un archivo `.gitignore` adecuado para un proyecto Maven o Gradle. En la raíz del proyecto debe haber un archivo `README.md` que incluya:

- Una breve descripción del proyecto.
- Instrucciones claras para compilar y ejecutar la aplicación.
- Ejemplos de uso de los endpoints principales con `curl` o una herramienta similar, como Postman.

## 8. Evaluación

El proyecto se evaluará según la rúbrica proporcionada. Los criterios principales son la corrección del modelo de datos y el uso de JPA, la calidad del diseño de la API y de la arquitectura por capas, el uso de DTO y validaciones, la calidad y legibilidad del código, y el control de versiones y la documentación (`README.md`).

### Rúbrica de calificación

| Criterio | Nivel bajo | Nivel intermedio | Nivel alto |
|---|---|---|---|
| CRUD y funcionalidad | Menos de la mitad de las operaciones básicas funcionan o la API no persiste los datos correctamente. **1 punto** | Faltan 1 o 2 operaciones CRUD o hay errores críticos en la lógica. Los filtros funcionan parcialmente. **4 puntos** | Todas las operaciones CRUD (creación, lectura, actualización y eliminación) de las entidades principales están implementadas y funcionan, incluidos los endpoints de búsqueda avanzada (filtros). **6 puntos** |
| Arquitectura por capas | Arquitectura plana (solo una o dos capas), sin separación de las responsabilidades básicas. **0 puntos** | La estructura es visible, pero hay fugas de responsabilidad entre capas. **2 puntos** | La arquitectura R-S-R-M (`Resource`, `Service`, `Repository`, `Model`) es estricta. La lógica de negocio reside exclusivamente en la capa de servicios. **4 puntos** |
| Modelo de datos y DTO | El modelo de datos no refleja el enunciado. Las relaciones fundamentales son incorrectas. No se utilizan DTO. **0 puntos** | Faltan 1 o 2 relaciones en las entidades (por ejemplo, una relación N:N mal implementada) o los DTO solo se utilizan parcialmente y se expone la entidad en alguna respuesta. **2 puntos** | Todas las entidades están bien definidas e incluyen todas las relaciones del enunciado. **5 puntos** |
| Calidad y legibilidad del código | El código es difícil de seguir, con variables sin sentido o sin estructura lógica. **0 puntos** | El código funciona, pero contiene bloques complejos o repetitivos que dificultan el mantenimiento. **1 punto** | El código es claro, conciso, está bien comentado y sigue las convenciones de codificación de Java. Se utiliza Spring adecuadamente. **2 puntos** |