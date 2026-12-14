package com.campus.events.mapper;

import com.campus.events.dto.RegistrationDto;
import com.campus.events.model.Registration;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RegistrationMapper {
    RegistrationDto toDto(Registration registration);
    List<RegistrationDto> toDto(List<Registration> registrations);
    Registration toEntity(RegistrationDto registrationDTO);
}
