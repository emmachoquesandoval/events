package com.campus.events.repository;

import com.campus.events.model.Event;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findAllByOrderByStartDateAsc();
    Event findById(long id);

    List<Event> id(Long id);
}
/**
 * Endpoints Bàsics (CRUD):
 * GET /events: Retorna una llista de tots els esdeveniments.
 * GET /events/{id}: Retorna els detalls d'un esdeveniment específic.
 * POST /events: Crea un nou esdeveniment.
 * PUT /events/{id}: Actualitza un esdeveniment existent.
 * DELETE /events/{id}: Elimina un esdeveniment.
 * Implementar operacions CRUD similars per a Participant.
 */
