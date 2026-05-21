package ua.opnu.labwork2.dto;

public record TrainerResponse(
        Long id,
        String firstName,
        String lastName,
        String specialization,
        String email
) {}