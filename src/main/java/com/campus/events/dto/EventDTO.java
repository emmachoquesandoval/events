package com.campus.events.dto;

import jakarta.persistence.Column;

import java.time.LocalDateTime;

public record EventDTO(
        String title,
        String description,
        String location,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime,
        Enum status
) {}
