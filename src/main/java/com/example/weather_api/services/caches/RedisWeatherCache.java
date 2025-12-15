package com.example.weather_api.services.caches;

import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RedisWeatherCache implements WeatherCache{
    @Override
    public Optional<WeatherResponseDTO> get(WeatherRequestDTO weatherRequestDTO) {
        return Optional.empty();
    }

    @Override
    public WeatherResponseDTO put(WeatherResponseDTO weatherResponseDTO) {
        return null;
    }
}
