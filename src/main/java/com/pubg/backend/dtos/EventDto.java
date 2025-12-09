package com.pubg.backend.dtos;

import lombok.Data;
import java.time.OffsetDateTime;

public class EventDto {

    @Data
    public static class CreateEventRequest {
        private String name;
        private OffsetDateTime startTime;
        private OffsetDateTime endTime;
        private String configJson;
    }

    @Data
    public static class EventResponse {
        private Long id;
        private String name;
        private OffsetDateTime startTime;
        private OffsetDateTime endTime;
        private String configJson;
        private boolean isActive;
    }
}
