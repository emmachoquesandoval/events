package com.campus.events.service;

import com.campus.events.dto.RegistrationDto;
import com.campus.events.mapper.RegistrationMapper;
import com.campus.events.model.Registration;
import com.campus.events.repository.RegistrationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class RegistrationService {
    private static final Logger log = LoggerFactory.getLogger(RegistrationService.class);

    @Autowired
    private RegistrationRepository registrationRepository;
    @Autowired
    private RegistrationMapper registrationMapper;

    public List<RegistrationDto> getAllRegistrations() {
        List<Registration> registrations = registrationRepository.findAll();
        return registrationMapper.toDto(registrations);
    }

    public RegistrationDto getRegistrationById(Long id) {
        Registration registration = registrationRepository.findById(id).orElse(null);
        return registrationMapper.toDto(registration);
    }

    public RegistrationDto addRegistration(RegistrationDto registrationDto) {
        Registration r = registrationMapper.toEntity(registrationDto);
        Registration savedRegistration = registrationRepository.save(r);
        return registrationMapper.toDto(savedRegistration);
    }

    public RegistrationDto updateRegistration(Long id, RegistrationDto registrationDTO) {
        Registration r = registrationRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Registration not found with id: " + id)
        );
        r.setRegistrationDate(registrationDTO.registrationDate());
        r.setStatus(registrationDTO.status());
        registrationRepository.save(r);
        return registrationMapper.toDto(r);
    }

    public void deleteRegistration(Long id) {
        Registration r = registrationRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Registration not found with id: " + id)
        );
        log.info("Registration with id: {} deleted", id);
        registrationRepository.deleteById(id);
    }
}
