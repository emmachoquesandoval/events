package com.campus.events.dto;

import java.time.LocalDateTime;

public record EventDto(
        String title,
        String description,
        String location,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime,
        Enum status
) {}
