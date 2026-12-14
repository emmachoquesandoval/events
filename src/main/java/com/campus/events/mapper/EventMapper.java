package com.campus.events.mapper;

import com.campus.events.dto.EventDto;
import com.campus.events.model.Event;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EventMapper {
    EventDto toDto(Event event);
    List<EventDto> toDto(List<Event> events);
    Event toEntity(EventDto eventDTO);
}
