package com.example.weather_api.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WeatherResponseDTO {
    private String address;
    private String timezone;
    private String description;
    private double tempMax;
    private double tempMin;
    private double tempAvg;
    private double dew;
    private double humidity;
    private double windSpeed;
    private String sunrise;
    private String sunset;
}
