package ua.opnu.labwork2.dto;

import java.time.LocalDateTime;

public record WorkoutResponse(
        Long id,
        String title,
        String description,
        LocalDateTime date,
        Integer durationMinutes
) {}