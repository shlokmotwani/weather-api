package com.example.weather_api.services.caches;

import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Optional;

@Service
public class RedisWeatherCache implements WeatherCache{
    private static final String KEY_PREFIX = "weather:";
    private final RedisTemplate<String, WeatherResponseDTO> redisTemplate;

    public RedisWeatherCache(RedisTemplate<String, WeatherResponseDTO> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public Optional<WeatherResponseDTO> get(WeatherRequestDTO weatherRequestDTO) {
        return Optional.ofNullable(
                redisTemplate.opsForValue().get(buildKey(weatherRequestDTO))
        );
    }

    @Override
    public void put(WeatherRequestDTO weatherRequestDTO, Mono<WeatherResponseDTO> weatherResponseDTO,
                    Duration ttl) {
        redisTemplate.opsForValue().set(buildKey(weatherRequestDTO), weatherResponseDTO.block(), ttl);
    }

    private String buildKey(WeatherRequestDTO weatherRequestDTO) {
        String address = weatherRequestDTO.getAddress();
        return KEY_PREFIX + address.trim().toLowerCase();
    }
}
