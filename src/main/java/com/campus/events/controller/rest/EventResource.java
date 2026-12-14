package com.campus.events.controller.rest;
import com.campus.events.dto.EventDto;
import com.campus.events.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(EventResource.EVENTS)
public class EventResource {
    public static final String EVENTS = "api/v1/events";

    @Autowired
    EventService eventService;

    @GetMapping
    public ResponseEntity<List<EventDto>> getAllEvents() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventDto> getEventById(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.getEventById(id));
    }

    @PostMapping
    public ResponseEntity<EventDto> createEvent(@RequestBody EventDto eventDTO) {
        EventDto edto = eventService.addEvent(eventDTO);
        return ResponseEntity.ok(edto);
    }

    @PutMapping("events/{id}")
    public ResponseEntity<EventDto> updateEvent(@PathVariable Long id, @RequestBody EventDto eventDTO) {
        EventDto edto = eventService.updateEvent(id, eventDTO);
        return ResponseEntity.ok(edto);
    }

    @DeleteMapping("events/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable("id") Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.ok(null);
    }
}
