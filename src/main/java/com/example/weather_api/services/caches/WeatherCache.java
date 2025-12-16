package com.example.weather_api.services.caches;
import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Optional;

public interface WeatherCache {
    Optional<WeatherResponseDTO> get(WeatherRequestDTO weatherRequestDTO);
    void put(WeatherRequestDTO weatherRequestDTO,
             Mono<WeatherResponseDTO> weatherResponseDTO,
             Duration ttl);
}
