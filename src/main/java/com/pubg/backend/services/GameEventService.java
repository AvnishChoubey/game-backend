package com.pubg.backend.services;

import com.pubg.backend.entities.GameEvent;
import com.pubg.backend.repositories.GameEventRepository;
import com.pubg.backend.dtos.EventDto.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class GameEventService {

    @Autowired GameEventRepository eventRepository;

    @Transactional
    @CacheEvict(value = "active_events", allEntries = true)
    public GameEvent createEvent(CreateEventRequest request) {
        GameEvent event = GameEvent.builder()
                .name(request.getName())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .configJson(request.getConfigJson())
                .build();
        return eventRepository.save(event);
    }

    @Transactional
    @CacheEvict(value = "active_events", allEntries = true)
    public GameEvent updateEvent(Long eventId, CreateEventRequest request) {
        GameEvent event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        event.setName(request.getName());
        event.setStartTime(request.getStartTime());
        event.setEndTime(request.getEndTime());
        event.setConfigJson(request.getConfigJson());

        return eventRepository.save(event);
    }

    @Cacheable(value = "active_events")
    public List<GameEvent> getActiveEvents() {
        return eventRepository.findActiveEvents(OffsetDateTime.now());
    }
}
