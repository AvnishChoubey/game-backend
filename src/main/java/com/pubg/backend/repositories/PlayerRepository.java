package com.pubg.backend.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pubg.backend.entities.Player;

@Repository
public interface PlayerRepository extends JpaRepository<Player, UUID>{

    Optional<Player> findByDeviceId(String deviceId);

    Optional<Player> findByUsername(String username);
    
}
