package com.example.weather_api.services;
import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import com.example.weather_api.mappers.WeatherMapper;
import com.example.weather_api.models.WeatherApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class VisualCrossingWeatherService implements IWeatherService {

    private final WebClient webClient;
    private final WeatherMapper weatherMapper;

    @Value("${VISUAL_CROSSING_API_KEY}")
    private String apiKey;

    public VisualCrossingWeatherService(WebClient webClient, WeatherMapper weatherMapper){
        this.webClient = webClient;
        this.weatherMapper = weatherMapper;
    }

    @Override
    public Mono<WeatherResponseDTO> getWeather(WeatherRequestDTO dto) {
        String address = dto.getAddress();
        Mono<WeatherApiResponse> weatherApiResponseMono =  webClient.get()
                .uri("{address}?unitGroup=us&key={apiKey}", address, apiKey)
                .retrieve()
                .bodyToMono(WeatherApiResponse.class);

        return weatherMapper.toWeatherResponseDTO(weatherApiResponseMono);
    }
}
