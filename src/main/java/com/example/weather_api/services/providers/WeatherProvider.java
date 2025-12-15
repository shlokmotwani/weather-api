package com.example.weather_api.services.providers;

import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import reactor.core.publisher.Mono;

public interface WeatherProvider {
    Mono<WeatherResponseDTO> getWeatherFromAPI(WeatherRequestDTO address);
}
