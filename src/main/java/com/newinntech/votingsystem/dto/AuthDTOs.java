package com.newinntech.votingsystem.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class AuthDTOs {
    public record LoginReq(@NotBlank @Email String email) {}
    public record LoginRes(String token) {}
}