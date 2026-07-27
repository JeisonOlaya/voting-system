package com.newinntech.votingsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.UUID;

public class CandidateDTOs {
    public record CandidateReq(
            @NotBlank(message = "El nombre es obligatorio") String name,
            @NotBlank(message = "El email es obligatorio") @Email(message = "Formato de email inválido") String email,
            String party
    ) {}

    public record CandidateRes(UUID id, String name, String email, String party, Integer votes) {}
}