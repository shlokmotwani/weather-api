package com.example.weather_api.exceptions;

public class ExternalWeatherApiException extends Exception{
    public ExternalWeatherApiException(String message){
        super(message);
    }
}
