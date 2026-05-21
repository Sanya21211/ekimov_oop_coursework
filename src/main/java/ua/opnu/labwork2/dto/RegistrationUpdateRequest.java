package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record RegistrationUpdateRequest(
        @NotNull(message = "Registration date is required")
        LocalDateTime registrationDate,

        @NotBlank(message = "Status is required")
        @Pattern(regexp = "PENDING|CONFIRMED|CANCELED|ATTENDED", message = "Status must be PENDING, CONFIRMED, CANCELED or ATTENDED")
        String status
) {}