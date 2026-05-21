package ua.opnu.labwork2.dto;

import java.time.LocalDateTime;

public record RegistrationResponse(
        Long id,
        LocalDateTime registrationDate,
        String status
) {}