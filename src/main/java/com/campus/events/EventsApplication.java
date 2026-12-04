package com.campus.events;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EventsApplication {

	public static void main(String[] args) {
		SpringApplication.run(EventsApplication.class, args);
	}

}
/*
* Modelo de Datos y DTOs
El modelo de datos no refleja el enunciado. Las relaciones fundamentales son incorrectas. No se utilizan DTOs.
0 puntos
Falta 1 o 2 relaciones en las Entidades (ej: N:N mal hecha) o los DTO se utilizan sólo parcialmente, exponiendo la entidad en alguna respuesta.
2 puntos
Todas las entidades están bien definidas e incluyen todas las relaciones del enunciado.
5 puntos
* */