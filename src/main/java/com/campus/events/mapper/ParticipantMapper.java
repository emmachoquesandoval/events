package com.campus.events.mapper;

import com.campus.events.dto.ParticipantDto;
import com.campus.events.model.Participant;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParticipantMapper {
    ParticipantDto toDto(Participant participant);
    List<ParticipantDto> toDto(List<Participant> participants);
    Participant toEntity(ParticipantDto participantDTO);
}
