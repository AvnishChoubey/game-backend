package com.pubg.backend.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pubg.backend.entities.PlayerProgression;
import com.pubg.backend.services.PlayerProgressionService;

@RestController
@RequestMapping("api/v1/players/{playerId}/progress")
public class PlayerProgressionController {
    @Autowired PlayerProgressionService playerProgressionService;
    
    @PostMapping("/")
    public ResponseEntity<?> upsert(@PathVariable Long playerId, @RequestBody PlayerProgression payload) {
        PlayerProgression newPlayerProgression = playerProgressionService.upsertProgression(playerId, payload);
        return ResponseEntity.ok(Map.of("status", "ok", "updatedAt", newPlayerProgression.getLastSavedAt().toString()));
    }
}
