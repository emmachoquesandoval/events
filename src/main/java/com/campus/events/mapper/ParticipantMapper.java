package com.campus.events.mapper;

import com.campus.events.dto.ParticipantDTO;
import com.campus.events.model.Participant;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParticipantMapper {
    ParticipantDTO toDto(Participant participant);
    List<ParticipantDTO> toDto(List<Participant> participants);
    Participant toEntity(ParticipantDTO participantDTO);
}
