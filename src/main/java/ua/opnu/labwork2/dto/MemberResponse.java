package ua.opnu.labwork2.dto;

public record MemberResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone
) {}