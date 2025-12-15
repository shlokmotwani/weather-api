package com.example.weather_api.controllers;

import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import com.example.weather_api.services.IWeatherService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    private final IWeatherService weatherService;

    public WeatherController(IWeatherService weatherService){
        this.weatherService = weatherService;
    }

    @GetMapping
    public Mono<WeatherResponseDTO> getWeatherInfo(@RequestParam("address") String address){
        WeatherRequestDTO weatherRequestDTO = new WeatherRequestDTO();
        weatherRequestDTO.setAddress(address);
        return weatherService.getWeather(weatherRequestDTO);
    }
}
