package com.pubg.backend.services;

import java.time.OffsetDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pubg.backend.entities.PlayerProgression;
import com.pubg.backend.repositories.PlayerProgressionRepository;
import com.pubg.backend.repositories.PlayerRepository;

@Service
public class PlayerProgressionService {
    @Autowired PlayerProgressionRepository playerProgressionRepository;
    @Autowired PlayerRepository playerRepository;

    @Transactional
    public PlayerProgression upsertProgression(Long playerId, PlayerProgression payload) {
        Optional<PlayerProgression> optionalProgress = playerProgressionRepository.findByPlayerIdAndGameId(playerId, payload.getGame());
        if(optionalProgress.isEmpty()) {
            PlayerProgression playerProgression = PlayerProgression.builder()
                                                                    .game(payload.getGame())
                                                                    .player(payload.getPlayer())
                                                                    .country(payload.getCountry())
                                                                    .gems(payload.getGems())
                                                                    .cash(payload.getCash())
                                                                    .gold(payload.getGold())
                                                                    .level(payload.getLevel())
                                                                    .rank(payload.getRank())
                                                                    .lastSavedAt(OffsetDateTime.now())
                                                                    .build();
            return playerProgressionRepository.save(playerProgression);
        } else {
            PlayerProgression myPlayerProgression = optionalProgress.get();
            myPlayerProgression.setCountry(payload.getCountry());
            myPlayerProgression.setCash(payload.getCash());
            myPlayerProgression.setGems(payload.getGems());
            myPlayerProgression.setGold(payload.getGold());
            myPlayerProgression.setLevel(payload.getLevel());
            myPlayerProgression.setRank(payload.getRank());
            myPlayerProgression.setLastSavedAt(OffsetDateTime.now());
            return playerProgressionRepository.save(myPlayerProgression);
        }
    }
}
