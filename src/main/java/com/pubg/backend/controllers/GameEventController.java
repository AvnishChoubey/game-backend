package com.pubg.backend.controllers;

import com.pubg.backend.dtos.EventDto.*;
import com.pubg.backend.entities.GameEvent;
import com.pubg.backend.services.GameEventService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
public class GameEventController {

    @Autowired GameEventService eventService;

    @PostMapping("/create")
    public ResponseEntity<GameEvent> createEvent(@RequestBody CreateEventRequest req) {
        return ResponseEntity.ok(eventService.createEvent(req));
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<GameEvent> updateEvent(
            @PathVariable Long eventId,
            @RequestBody CreateEventRequest req) {
        return ResponseEntity.ok(eventService.updateEvent(eventId, req));
    }

    @GetMapping("/active")
    public ResponseEntity<List<GameEvent>> getActiveEvents() {
        return ResponseEntity.ok(eventService.getActiveEvents());
    }
}
