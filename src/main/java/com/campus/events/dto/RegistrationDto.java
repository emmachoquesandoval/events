package com.campus.events.dto;

import java.time.LocalDate;

public record RegistrationDto(
        LocalDate registrationDate,
        Enum status
) {}
