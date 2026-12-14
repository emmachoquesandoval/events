package com.campus.events.dto;

import com.campus.events.model.RegistrationStatus;

import java.time.LocalDate;

public record RegistrationDto(
        LocalDate registrationDate,
        // Se ha cambiado Enum status por:
        RegistrationStatus status
) {}
