package com.example.weather_api.services.caches;
import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import java.util.Optional;

public interface WeatherCache {
    Optional<WeatherResponseDTO> get(WeatherRequestDTO weatherRequestDTO);
    WeatherResponseDTO put(WeatherResponseDTO weatherResponseDTO);
}
