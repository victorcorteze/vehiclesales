package com.example.vehiclesales.exception;

import org.springframework.http.HttpStatus;

public class ApiErrors {
    public static ApiError of(HttpStatus status, String message) {
        return new ApiError(status.value(), message);
    }

    public record ApiError(int status, String message) {}
}