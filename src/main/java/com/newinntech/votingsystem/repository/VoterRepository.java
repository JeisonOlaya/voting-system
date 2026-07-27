package com.newinntech.votingsystem.repository;

import com.newinntech.votingsystem.model.Voter;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface VoterRepository extends JpaRepository<Voter, UUID> {
    Optional<Voter> findByEmail(String email);
    boolean existsByEmail(String email);
}