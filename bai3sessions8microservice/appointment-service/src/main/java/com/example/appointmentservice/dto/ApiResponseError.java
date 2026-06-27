package com.example.appointmentservice.dto;

import java.time.LocalDateTime;

public class ApiResponseError {
    private String message;
    private int status;
    private String error;
    private String timestamp;

    // Constructor mặc định
    public ApiResponseError() {
    }

    // Constructor với 3 tham số
    public ApiResponseError(String message, int status, String error) {
        this.message = message;
        this.status = status;
        this.error = error;
        this.timestamp = LocalDateTime.now().toString();
    }

    // Constructor với 4 tham số
    public ApiResponseError(String message, int status, String error, String timestamp) {
        this.message = message;
        this.status = status;
        this.error = error;
        this.timestamp = timestamp;
    }

    // Getters
    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getTimestamp() {
        return timestamp;
    }

    // Setters
    public void setMessage(String message) {
        this.message = message;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setError(String error) {
        this.error = error;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}