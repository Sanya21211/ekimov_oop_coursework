package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;

public record TrainerUpdateRequest(
        @NotBlank(message = "First name is required")
        @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
        String lastName,

        @NotBlank(message = "Specialization is required")
        @Size(min = 2, max = 150, message = "Specialization must be between 2 and 150 characters")
        String specialization,

        @NotBlank(message = "Email is required")
        @Email(message = "Email should be valid")
        @Size(max = 100, message = "Email must not exceed 100 characters")
        String email
) {}