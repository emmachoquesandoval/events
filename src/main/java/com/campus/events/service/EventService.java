package com.campus.events.service;

import com.campus.events.dto.EventDTO;
import com.campus.events.mapper.EventMapper;
import com.campus.events.model.Event;
import com.campus.events.repository.EventRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.logging.Logger;

@Service
public class EventService {
    private static final Logger log = (Logger) LoggerFactory.getLogger(EventService.class);


    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private EventMapper eventMapper;

    public List<EventDTO> getAllEvents() {
        List<Event> events = eventRepository.findAllByOrderByStartDateAsc();
        return eventMapper.toDto(events);
    }

    public EventDTO getEventById(Long id) {
        Event event = eventRepository.findById(id).orElse(null);
        return eventMapper.toDto(event);
    }

    public EventDTO addEvent(EventDTO eventDTO) {
        Event e =  eventMapper.toEntity(eventDTO);
        Event savedEvent = eventRepository.save(e);
        return eventMapper.toDto(savedEvent);
    }

    public EventDTO updateEvent(Long id, EventDTO eventDTO) {
        Event e = eventRepository.findById(id).orElseThrow(
                ()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,  String.format("Event not found with id %s", id)
                )
        );
        e.setTitle(eventDTO.title());
        e.setDescription(eventDTO.description());
        e.setLocation(eventDTO.location());
        e.setStartDateTime(eventDTO.startDateTime());
        e.setEndDateTime(eventDTO.endDateTime());
        e.setStatus(eventDTO.status());
        eventRepository.save(e);
        return eventMapper.toDto(e);
    }
    public void deleteEvent(Long id) {
        Event event = eventRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,  String.format("Event not found with id %s", id)
                )
        );
        log.info("Deleting event with id {}");
        eventRepository.deleteById(id);
    }
}