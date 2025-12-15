package com.example.weather_api.models;

import java.util.List;

public class WeatherApiResponse {
    private String address;
    private String timezone;
    private String description;
    private List<Day> days;

    public static class Day {
        private double tempmax;
        private double tempmin;
        private double temp;
        private double dew;
        private double humidity;
        private double windspeed;
        private String sunrise;
        private String sunset;
    }
}
