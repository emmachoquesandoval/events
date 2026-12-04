package com.campus.events.mapper;

import com.campus.events.dto.EventDTO;
import com.campus.events.dto.ParticipantDTO;
import com.campus.events.model.Event;
import com.campus.events.model.Participant;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParticipantMapper {
    ParticipantDTO toDTO(Participant participant);
    List<ParticipantDTO> toDTO(List<Participant> participants);
    Participant toEntity(ParticipantDTO participantDTO);
}
