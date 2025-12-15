package com.example.weather_api.services;

import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import com.example.weather_api.services.caches.WeatherCache;
import com.example.weather_api.services.providers.WeatherProvider;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import java.util.Optional;

@Service
public class WeatherServiceImpl implements WeatherService {
    private final WeatherCache weatherCache;
    private final WeatherProvider weatherProvider;

    public WeatherServiceImpl(WeatherProvider weatherProvider, WeatherCache weatherCache){
        this.weatherCache = weatherCache;
        this.weatherProvider = weatherProvider;
    }

    @Override
    public Mono<WeatherResponseDTO> getWeather(WeatherRequestDTO weatherRequestDTO) {
        return this.getWeatherFromAPI(weatherRequestDTO);
    }

    @Override
    public Optional<WeatherResponseDTO> getWeatherFromCache(WeatherRequestDTO weatherRequestDTO) {
        return Optional.empty();
    }

    @Override
    public Mono<WeatherResponseDTO> getWeatherFromAPI(WeatherRequestDTO weatherRequestDTO) {
        return weatherProvider.getWeatherFromAPI(weatherRequestDTO);
    }
}
