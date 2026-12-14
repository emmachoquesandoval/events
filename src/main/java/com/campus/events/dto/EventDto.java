package com.campus.events.dto;

import com.campus.events.model.EventStatus;

import java.time.LocalDateTime;

public record EventDto(
        String title,
        String description,
        String location,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime,
        // cambio: Enum status
        EventStatus status
) {}
