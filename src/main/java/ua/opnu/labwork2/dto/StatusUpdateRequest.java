package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record StatusUpdateRequest(
        @NotBlank(message = "Status is required")
        @Pattern(regexp = "PENDING|CONFIRMED|CANCELED|ATTENDED", message = "Invalid status value")
        String status
) {}