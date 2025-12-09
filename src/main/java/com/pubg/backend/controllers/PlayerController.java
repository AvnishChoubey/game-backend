package com.pubg.backend.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pubg.backend.dtos.PlayerDto.*;
import com.pubg.backend.services.PlayerService;

@RestController
@RequestMapping("/api/v1/players")
public class PlayerController {
    @Autowired PlayerService playerService;

    @PostMapping("/register")
    public ResponseEntity<CreateResponse> create(@Validated @RequestBody CreateRequest createRequest) {
        return playerService.createPlayer(createRequest);
    }
}
