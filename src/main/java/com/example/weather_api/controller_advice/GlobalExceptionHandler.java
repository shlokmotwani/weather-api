package com.example.weather_api.controller_advice;

import com.example.weather_api.exceptions.AddressNotFoundException;
import com.example.weather_api.exceptions.ErrorResponse;
import com.example.weather_api.exceptions.ExternalWeatherApiException;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler(AddressNotFoundException.class)
//    public Mono<ResponseEntity<String>> handleAddressNotFoundException(AddressNotFoundException e){
//        return Mono.just(
//                ResponseEntity.status(HttpStatus.NOT_FOUND)
//                        .body(e.getMessage())
//        );
//    }

    @ExceptionHandler(AddressNotFoundException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleAddressNotFound(
            AddressNotFoundException e,
            ServerWebExchange exchange) {

        return Mono.just(
                ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ErrorResponse(
                                404,
                                "NOT_FOUND",
                                e.getMessage(),
                                exchange.getRequest().getPath().value()
                        ))
        );
    }

    @ExceptionHandler(BadRequestException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleBadRequestException(
            BadRequestException e,
            ServerWebExchange exchange){
        return Mono.just(
                ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new ErrorResponse(
                                400,
                                "BAD_REQUEST",
                                e.getMessage(),
                                exchange.getRequest().getPath().value()
                        ))
        );
    }

    @ExceptionHandler(ExternalWeatherApiException.class)
    public Mono<ResponseEntity<String>> handleExternalWeatherApiException(ExternalWeatherApiException e){
        return Mono.just(
                ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(e.getMessage())
        );
    }

    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<String>> handleGenericException(Exception ex) {
        return Mono.just(
                ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("Unexpected error: " + ex.getMessage())
        );
    }
}
