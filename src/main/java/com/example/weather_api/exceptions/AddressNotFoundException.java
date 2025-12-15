package com.example.weather_api.exceptions;

public class AddressNotFoundException extends Exception{
    public AddressNotFoundException(String message){
        super(message);
    }
}
