package com.example.weather_api.services;
import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import reactor.core.publisher.Mono;
import java.util.Optional;

public interface WeatherService {
    Mono<WeatherResponseDTO> getWeather(WeatherRequestDTO weatherRequestDTO);
    Optional<WeatherResponseDTO> getWeatherFromCache(WeatherRequestDTO weatherRequestDTO);
    Mono<WeatherResponseDTO> getWeatherFromAPI(WeatherRequestDTO weatherRequestDTO);
}
