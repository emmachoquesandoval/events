package com.campus.events.controller.rest;

import com.campus.events.dto.ParticipantDto;
import com.campus.events.service.ParticipantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ParticipantResource.PARTICIPANTS)
public class ParticipantResource {
    public static final String PARTICIPANTS = "api/v1/participants";

    @Autowired
    private ParticipantService participantService;

    @GetMapping
    public ResponseEntity<List<ParticipantDto>> getAllParticipants() {
        return ResponseEntity.ok(participantService.getAllParticipants());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ParticipantDto> getParticipantById(@PathVariable Long id) {
        return ResponseEntity.ok(participantService.getParticipantById(id));
    }

    @PostMapping
    public ResponseEntity<ParticipantDto> createParticipant(@RequestBody ParticipantDto participantDto) {
        ParticipantDto pdto = participantService.addParticipant(participantDto);
        return ResponseEntity.ok(pdto);
    }

    @PutMapping("participants/{id}")
    public ResponseEntity<ParticipantDto> updateParticipant(@PathVariable Long id, @RequestBody ParticipantDto participantDto) {
        ParticipantDto pdto = participantService.updateParticipant(id, participantDto);
        return ResponseEntity.ok(pdto);
    }

    @DeleteMapping("participants/{id}")
    public ResponseEntity<Void> deleteParticipant(@PathVariable("id") Long id) {
        participantService.deleteParticipant(id);
        return ResponseEntity.ok(null);
    }
}
