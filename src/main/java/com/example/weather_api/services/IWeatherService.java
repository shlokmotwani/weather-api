package com.example.weather_api.services;
import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import reactor.core.publisher.Mono;

public interface IWeatherService {
    Mono<WeatherResponseDTO> getWeather(WeatherRequestDTO address);
}
