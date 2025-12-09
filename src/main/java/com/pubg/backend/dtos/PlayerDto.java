package com.pubg.backend.dtos;

import java.util.UUID;

import com.pubg.backend.enums.Platform;

import lombok.Data;

public class PlayerDto {
    @Data
    public static class CreateRequest {
        public String deviceId;
        public String username;
        public Platform platform;
        public String country;
        public String metadata;
    }

    @Data
    public static class CreateResponse {
        public UUID playerId;
        public String username;
        public String createdAt;
    }
}
