package com.newinntech.votingsystem.repository;

import com.newinntech.votingsystem.model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.UUID;

public interface VoteRepository extends JpaRepository<Vote, UUID> {
    long count();
}