package com.newinntech.votingsystem.service;

import com.newinntech.votingsystem.dto.AuthDTOs.LoginReq;
import com.newinntech.votingsystem.dto.AuthDTOs.LoginRes;
import com.newinntech.votingsystem.exception.CustomExceptions.ResourceNotFoundException;
import com.newinntech.votingsystem.repository.VoterRepository;
import com.newinntech.votingsystem.security.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final VoterRepository voterRepository;
    private final JwtUtil jwtUtil;

    public AuthService(VoterRepository voterRepository, JwtUtil jwtUtil) {
        this.voterRepository = voterRepository;
        this.jwtUtil = jwtUtil;
    }

    public LoginRes login(LoginReq req) {
        // En un entorno real se usaría PasswordEncoder, aquí solo verificamos que el Votante exista.
        voterRepository.findByEmail(req.email())
                .orElseThrow(() -> new ResourceNotFoundException("Votante no registrado."));

        String token = jwtUtil.generateToken(req.email());
        return new LoginRes(token);
    }
}