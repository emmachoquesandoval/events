package com.campus.events.dto;

import jakarta.persistence.Column;

public record EventDTO(
        String title,
        String description,
        String location,
        String startDateTime,
        String endDateTime,
        Enum status
) {}
