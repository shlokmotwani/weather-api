package com.example.weather_api.exceptions;

public record ErrorResponse(
        int status,
        String error,
        String message,
        String path
) {}

