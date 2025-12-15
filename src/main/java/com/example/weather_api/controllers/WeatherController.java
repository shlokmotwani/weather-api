package com.example.weather_api.controllers;

import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import com.example.weather_api.services.IWeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    private IWeatherService weatherService;

    public WeatherController(IWeatherService weatherService){
        this.weatherService = weatherService;
    }

    @GetMapping()
    public Mono<WeatherResponseDTO> getWeatherInfo(@RequestBody WeatherRequestDTO weatherRequestDTO){
        return weatherService.getWeather(weatherRequestDTO);
    }
}
