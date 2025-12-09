package com.pubg.backend.configuration;

import java.time.Duration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;

@Configuration
public class RedisConfig {
    @Bean
    public RedisCacheManager cacheManager(RedisConnectionFactory connectionFactory) {
    // @SuppressWarnings("unchecked")
    // RedisSerializer<Object> valueSerializer = (RedisSerializer<Object>) new GenericJacksonJsonRedisSerializer();

    GenericJacksonJsonRedisSerializer valueSerializer = 
                GenericJacksonJsonRedisSerializer.builder().build();

        RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(10)) // Default TTL
                .disableCachingNullValues()
                .serializeValuesWith(RedisSerializationContext.SerializationPair
                        .fromSerializer(valueSerializer));

        return RedisCacheManager.builder(connectionFactory)
                .cacheDefaults(config)
                .withCacheConfiguration("leaderboards", config.entryTtl(Duration.ofMinutes(5)))
                .withCacheConfiguration("country_leaderboards", config.entryTtl(Duration.ofMinutes(5)))
                .withCacheConfiguration("active_events", config.entryTtl(Duration.ofHours(1)))
                .build();
    }   
}
