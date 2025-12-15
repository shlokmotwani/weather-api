package com.example.weather_api.dtos;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
public class WeatherRequestDTO {
    @NonNull
    private String address;
}
