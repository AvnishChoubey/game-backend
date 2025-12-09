package com.pubg.backend.services;

import java.time.OffsetDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pubg.backend.dtos.PlayerDto.CreateRequest;
import com.pubg.backend.dtos.PlayerDto.CreateResponse;
import com.pubg.backend.entities.Player;
import com.pubg.backend.repositories.PlayerRepository;

@Service
public class PlayerService {
    @Autowired PlayerRepository playerRepository;

    @Transactional
    public ResponseEntity<CreateResponse> createPlayer(CreateRequest createRequest) {
        Optional<Player> optionalPlayer = playerRepository.findByUsername(createRequest.getUsername());
        if(optionalPlayer.isPresent()) {
            throw new RuntimeException("User already present.");
        }
        Player player = Player.builder()
                            .deviceId(createRequest.getDeviceId())
                            .username(createRequest.getUsername())
                            .platform(createRequest.getPlatform())
                            .createdAt(OffsetDateTime.now())
                            .lastActiveAt(OffsetDateTime.now())
                            .build();

        Player savedPlayer = playerRepository.save(player);
        CreateResponse response = new CreateResponse();
        response.setPlayerId(savedPlayer.getId());
        response.setUsername(savedPlayer.getUsername());
        response.setCreatedAt(savedPlayer.getCreatedAt().toString());
        return ResponseEntity.status(201).body(response);
    }
}
