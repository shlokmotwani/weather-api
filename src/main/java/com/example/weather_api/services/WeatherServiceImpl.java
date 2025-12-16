package com.example.weather_api.services;

import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import com.example.weather_api.services.caches.WeatherCache;
import com.example.weather_api.services.providers.WeatherProvider;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Optional;

@Service
public class WeatherServiceImpl implements WeatherService {
    private final WeatherCache weatherCache;
    private final WeatherProvider weatherProvider;
    private static final Duration CACHE_TTL = Duration.ofHours(12);

    public WeatherServiceImpl(WeatherProvider weatherProvider, WeatherCache weatherCache){
        this.weatherCache = weatherCache;
        this.weatherProvider = weatherProvider;
    }

    @Override
    public WeatherResponseDTO getWeather(WeatherRequestDTO weatherRequestDTO) {
        String address = weatherRequestDTO.getAddress();

        // 1️⃣ Cache lookup
        return weatherCache.get(weatherRequestDTO)
                .orElseGet(() -> {

                    // 2️⃣ Cache miss → fetch from provider
                    Mono<WeatherResponseDTO> fresh =
                            weatherProvider.getWeatherFromAPI(weatherRequestDTO);
                    System.out.println("Made a REST API call");

                    // 3️⃣ Store in cache
                    weatherCache.put(weatherRequestDTO, fresh, CACHE_TTL);

                    // 4️⃣ Return result
                    return fresh.block();
                });
    }
}
