package com.campus.events.dto;

import java.time.LocalDate;

public record RegistrationDTO(
        LocalDate registrationDate,
        Enum status
) {}
