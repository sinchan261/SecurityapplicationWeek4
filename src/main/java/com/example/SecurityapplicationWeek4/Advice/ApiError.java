package com.example.SecurityapplicationWeek4.Advice;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;

@Data
public class ApiError {
    private LocalDate timeStamp;
    private String error;
    private HttpStatus statusCode;
    public ApiError(String error, HttpStatus statusCode) {
        this();
        this.statusCode = statusCode;
        this.error = error;
    }
    public ApiError() {
     this.timeStamp = LocalDate.now();

    }


}
