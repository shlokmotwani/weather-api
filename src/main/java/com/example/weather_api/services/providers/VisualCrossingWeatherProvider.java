package com.example.weather_api.services.providers;

import com.example.weather_api.dtos.WeatherRequestDTO;
import com.example.weather_api.dtos.WeatherResponseDTO;
import com.example.weather_api.exceptions.AddressNotFoundException;
import com.example.weather_api.exceptions.ExternalWeatherApiException;
import com.example.weather_api.mappers.WeatherMapper;
import com.example.weather_api.models.WeatherApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class VisualCrossingWeatherProvider implements WeatherProvider {

    private final WebClient webClient;
    private final WeatherMapper weatherMapper;

    @Value("${VISUAL_CROSSING_API_KEY}")
    private String apiKey;

    public VisualCrossingWeatherProvider(WebClient webClient, WeatherMapper weatherMapper){
        this.webClient = webClient;
        this.weatherMapper = weatherMapper;
    }

    @Override
    public Mono<WeatherResponseDTO> getWeatherFromAPI(WeatherRequestDTO weatherRequestDTO) {
        String address = weatherRequestDTO.getAddress();
//        Mono<WeatherApiResponse> weatherApiResponseMono =  webClient.get()
//                .uri("{address}?unitGroup=us&key={apiKey}", address, apiKey)
//                .retrieve()
//                .onStatus(
//                        HttpStatusCode::is4xxClientError,
//                        clientResponse -> clientResponse.bodyToMono(String.class)
//                                .flatMap(body -> Mono.error(new AddressNotFoundException("Invalid address: " + address)))
//                )
//                .onStatus(
//                        HttpStatusCode::is5xxServerError,
//                        clientResponse -> clientResponse.bodyToMono(String.class)
//                                .flatMap(body -> Mono.error(new ExternalWeatherApiException("External API error")))
//                )
//                .bodyToMono(WeatherApiResponse.class);



        Mono<WeatherApiResponse> weatherApiResponseMono =  webClient.get()
                .uri("{address}?unitGroup=us&key={apiKey}", address, apiKey)
                .retrieve()
                .onStatus(
                        HttpStatusCode::is4xxClientError,
                        clientResponse -> {
                            System.out.println("🌩 External API returned 4xx for address=" + address);
                            return Mono.error(new AddressNotFoundException("Invalid address: " + address));
                        }
                )
                .onStatus(
                        HttpStatusCode::is5xxServerError,
                        clientResponse -> clientResponse.bodyToMono(String.class)
                                .flatMap(body -> Mono.error(new ExternalWeatherApiException("External API error")))
                )
                .bodyToMono(WeatherApiResponse.class);

        return weatherMapper.toWeatherResponseDTO(weatherApiResponseMono);
    }
}
