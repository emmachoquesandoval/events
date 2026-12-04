package com.campus.events.mapper;

import com.campus.events.dto.EventDTO;
import com.campus.events.model.Event;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EventMapper {
    EventDTO toDto(Event event);
    List<EventDTO> toDto(List<Event> events);
    Event toEntity(EventDTO eventDTO);
}
