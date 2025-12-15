package com.example.weather_api.mappers;

import com.example.weather_api.dtos.WeatherResponseDTO;
import com.example.weather_api.models.WeatherApiResponse;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class WeatherMapper {
    public Mono<WeatherResponseDTO> toWeatherResponseDTO(Mono<WeatherApiResponse> weatherApiResponseMono){
        return weatherApiResponseMono.map(apiResponse -> {
            WeatherApiResponse.Day today = apiResponse.getDays().get(0);

            WeatherResponseDTO dto = new WeatherResponseDTO();
            dto.setAddress(apiResponse.getAddress());
            dto.setTimezone(apiResponse.getTimezone());
            dto.setDescription(apiResponse.getDescription());
            dto.setTempMax(today.getTempmax());
            dto.setTempMin(today.getTempmin());
            dto.setTempAvg(today.getTemp());
            dto.setDew(today.getDew());
            dto.setHumidity(today.getHumidity());
            dto.setWindSpeed(today.getWindspeed());
            dto.setSunrise(today.getSunrise());
            dto.setSunset(today.getSunset());

            return dto;
        });
    }
}
