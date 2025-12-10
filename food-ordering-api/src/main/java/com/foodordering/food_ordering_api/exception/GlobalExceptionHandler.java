package com.foodordering.food_ordering_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice // Sinasabi nito kay Spring: "Makinig ka sa errors ng lahat ng Controllers"
public class GlobalExceptionHandler {
    // Hinahandle nito lahat ng RuntimeException (gaya ng "User not found" o "Out of Stock")
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntimeException(RuntimeException ex) {

        // Gumawa ng malinis na error messsage
        ErrorResponse error = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(), // 400
                ex.getMessage() // Yung message na nilagay natin sa throw new RuntimeException("...")
        );

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
