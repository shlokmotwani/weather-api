package com.example.weather_api.services;
import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class VisualCrossingWeatherService implements IWeatherService {

    @Override
    public WeatherResponseDTO getWeatherInfo(WeatherRequestDTO address) {
        return new WeatherResponseDTO();
    }
}
