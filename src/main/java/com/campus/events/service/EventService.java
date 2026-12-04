package com.campus.events.service;

import com.campus.events.dto.EventDTO;
import com.campus.events.mapper.EventMapper;
import com.campus.events.model.Event;
import com.campus.events.repository.EventRepository;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private EventMapper eventMapper;

    public List<EventDTO> getAllEvents() {
        List<Event> ev = eventRepository.findAllByOrderByStartDateAsc();
        return eventMapper.toDto(ev);
    }

    public EventDTO getEventById(Long id) {
        Event event = eventRepository.findById(id).orElse(null);
        return eventMapper.toDto(event);
    }

    public EventDTO addEvent(EventDTO eventDTO) {
        Event event = eventMapper.toEntity(eventDTO);
        eventRepository.save(event);
        return eventMapper.toDto(event);
    }
}
