package com.campus.events.controller.rest;

import com.campus.events.dto.RegistrationDto;
import com.campus.events.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(RegistrationResource.REGISTRATIONS)
public class RegistrationResource {
    public static final String REGISTRATIONS = "api/v1/registrations";

    @Autowired
    RegistrationService registrationService;

    @GetMapping
    public ResponseEntity<List<RegistrationDto>> getAllRegistrations() {
        return ResponseEntity.ok(registrationService.getAllRegistrations());
    }

    @GetMapping("/events/{eventId}/registrations")
    public ResponseEntity<RegistrationDto> getRegistrationById(@PathVariable Long eventId) {
        return ResponseEntity.ok(registrationService.getRegistrationById(eventId));
    }

    @PostMapping("/events/{eventID}/registrations")
    public ResponseEntity<RegistrationDto> createRegistration(@PathVariable RegistrationDto registrationDto) {
        RegistrationDto rdto = registrationService.addRegistration(registrationDto);
        return ResponseEntity.ok(rdto);
    }

    @PutMapping("/registrations/{id}")
    public ResponseEntity<RegistrationDto> updateRegistration(@PathVariable Long id, @RequestBody RegistrationDto registrationDto) {
        RegistrationDto rdto = registrationService.updateRegistration(id, registrationDto);
        return ResponseEntity.ok(rdto);
    }

    @DeleteMapping("/registrations/{id}")
    public ResponseEntity<Void> deleteRegistration(@PathVariable("id") Long id) {
        registrationService.deleteRegistration(id);
        return ResponseEntity.noContent().build();
    }

}
