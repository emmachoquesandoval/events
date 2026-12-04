package com.campus.events.mapper;

import com.campus.events.dto.RegistrationDTO;
import com.campus.events.model.Registration;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RegistrationMapper {
    RegistrationDTO toDTO(Registration registration);
    List<RegistrationDTO> toDTOs(List<Registration> registrations);
    Registration toEntity(RegistrationDTO registrationDTO);
}
