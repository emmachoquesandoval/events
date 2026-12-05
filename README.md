# Campus Events API

Proyecto backend para gestionar eventos de un campus, participantes e inscripciones. Los requisitos y la rúbrica de evaluación están disponibles en [Tasca.md](Tasca.md).

## Estado del proyecto

El proyecto está en desarrollo: dispone de entidades, repositorios, servicios y DTO, pero todavía no tiene controladores REST. Por tanto, los endpoints solicitados en la tarea y los ejemplos de `curl` de abajo aún no funcionan. También quedan pendientes, entre otros requisitos, las validaciones, el filtro por estado y la configuración final de PostgreSQL.

La tarea solicita Spring Boot 3; actualmente el proyecto declara Spring Boot 4.2.0 en `pom.xml`, por lo que hay que revisar esta diferencia antes de la entrega.

## Tecnologías y estructura

- Java 21 y Spring Boot 4.2.0.
- Maven Wrapper para compilar y ejecutar.
- Spring Data JPA y H2 en memoria; el controlador de PostgreSQL está incluido como dependencia.
- MapStruct para convertir entre entidades y DTO.
- `model`: entidades JPA; `repository`: acceso a datos; `service`: operaciones de negocio; `dto` y `mapper`: transferencia y conversión de datos.

## Compilación y ejecución

Requisitos: JDK 21 y conexión a Internet para descargar Maven y las dependencias en la primera ejecución. Desde la raíz del proyecto:

```bash
./mvnw clean package
./mvnw spring-boot:run
```

Para ejecutar las pruebas por separado:

```bash
./mvnw test
```

En Windows, utiliza `mvnw.cmd` en lugar de `./mvnw`.

## Base de datos de desarrollo

La aplicación usa H2 en memoria y carga datos iniciales desde `src/main/resources/data.sql`. Los datos desaparecen al detenerla. Con la aplicación en marcha, abre [http://localhost:8080/h2-console](http://localhost:8080/h2-console) y utiliza los valores de `src/main/resources/application.yaml`:

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:testdb` |
| User Name | `emma` |
| Password | `http` |

Por ejemplo, ejecuta `SELECT * FROM event;`. Estas credenciales son únicamente para desarrollo. Para la entrega, debe configurarse y verificarse la conexión a PostgreSQL.

## API prevista

La tarea define el prefijo `/api/v1` y operaciones CRUD para eventos y participantes, gestión de inscripciones y filtrado de eventos por estado. Aún es necesario implementar los controladores y completar estas operaciones. Como referencia, una vez implementadas, se podrán probar consultas como estas:

```bash
curl http://localhost:8080/api/v1/events
curl http://localhost:8080/api/v1/participants
curl 'http://localhost:8080/api/v1/events?status=PLANNED'
```

Consulta [Tasca.md](Tasca.md) para el listado completo de endpoints y requisitos pendientes.
