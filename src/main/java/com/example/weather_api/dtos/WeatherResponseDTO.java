package com.example.weather_api.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WeatherResponseDTO {
    private String address;
    private String timezone;
    private String description;
    private float tempMax;
    private float tempMin;
    private float tempAvg;
    private float dew;
    private float humidity;
    private float windSpeed;
    private String sunrise;
    private String sunset;
}
