package com.campus.events.service;

import com.campus.events.dto.ParticipantDto;
import com.campus.events.mapper.ParticipantMapper;
import com.campus.events.model.Participant;
import com.campus.events.repository.ParticipantRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ParticipantService {
    private static final Logger log = LoggerFactory.getLogger(ParticipantService.class);

    @Autowired
    private ParticipantRepository participantRepository;
    @Autowired
    private ParticipantMapper participantMapper;

    public List<ParticipantDto> getAllParticipants() {
        List<Participant> participants = participantRepository.findAll();
        return participantMapper.toDto(participants);
    }

    public ParticipantDto getParticipantById(Long id) {
        Participant participant = participantRepository.findById(id).orElse(null);
        return participantMapper.toDto(participant);
    }

    public ParticipantDto addParticipant(ParticipantDto participantDto) {
        Participant p = participantMapper.toEntity(participantDto);
        Participant savedParticipant = participantRepository.save(p);
        return participantMapper.toDto(savedParticipant);
    }

    public ParticipantDto updateParticipant(Long id, ParticipantDto participantDTO) {
        Participant p = participantRepository.findById(id).orElseThrow(
                ()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,  String.format("Participant not found with id %s", id)
                )
        );
        p.setName(participantDTO.name());
        p.setEmail(participantDTO.email());
        participantRepository.save(p);
        return participantMapper.toDto(p);
    }

    public void deleteParticipant(Long id) {
        Participant p = participantRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,  String.format("Participant not found with id %s", id)
                )
        );
        log.info("Deleting participant with id {}", id);
        participantRepository.deleteById(id);
    }
}
