package com.example.weather_api.services;
import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public interface IWeatherService {
    Mono<WeatherResponseDTO> getWeather(WeatherRequestDTO address);
}
