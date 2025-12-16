package com.example.weather_api.services;
import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import reactor.core.publisher.Mono;
import java.util.Optional;

public interface WeatherService {
    WeatherResponseDTO getWeather(WeatherRequestDTO weatherRequestDTO);
}
