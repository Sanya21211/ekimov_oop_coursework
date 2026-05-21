package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

public record WorkoutCreateRequest(
        @NotBlank(message = "Title is required")
        @Size(min = 2, max = 150, message = "Title must be between 2 and 150 characters")
        String title,

        @NotBlank(message = "Description is required")
        @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
        String description,

        @NotNull(message = "Date is required")
        @Future(message = "Workout date must be in the future")
        LocalDateTime date,

        @NotNull(message = "Duration is required")
        @Positive(message = "Duration must be a positive number")
        Integer durationMinutes,

        @NotNull(message = "Trainer ID is required")
        Long trainerId,

        List<Long> workoutTypeIds
) {}