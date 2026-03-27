package com.example.SecurityapplicationWeek4.Advice;


import com.example.SecurityapplicationWeek4.Exceptions.ResourceNotFoundexception;
import io.jsonwebtoken.JwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;



@RestControllerAdvice
public class GlobalExceptionHandeler {
    @ExceptionHandler(ResourceNotFoundexception.class)
    public ResponseEntity<ApiError> handleResource( ResourceNotFoundexception e){
        ApiError apiError = new ApiError(e.getLocalizedMessage(), HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);

    }
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiError> handleAuthenticationException(AuthenticationException ex){
      ApiError apierror = new ApiError(ex.getLocalizedMessage(),HttpStatus.UNAUTHORIZED);
return new ResponseEntity<>(apierror,HttpStatus.UNAUTHORIZED);

    }
    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ApiError>handleJwtException(JwtException ex){
        ApiError apierror = new ApiError(ex.getLocalizedMessage(),HttpStatus.UNAUTHORIZED);
        return new ResponseEntity<>(apierror,HttpStatus.UNAUTHORIZED);
    }
}
