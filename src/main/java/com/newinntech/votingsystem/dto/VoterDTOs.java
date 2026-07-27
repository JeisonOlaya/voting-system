package com.newinntech.votingsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.UUID;

public class VoterDTOs {
    public record VoterReq(
            @NotBlank(message = "El nombre es obligatorio") String name,
            @NotBlank(message = "El email es obligatorio") @Email(message = "Formato de email inválido") String email
    ) {}

    public record VoterRes(UUID id, String name, String email, Boolean hasVoted) {}
}