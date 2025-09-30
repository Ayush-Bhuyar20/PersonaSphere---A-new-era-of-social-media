package com.personasphere.server.exceptions;

import com.personasphere.server.dto.error.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice // This annotation makes it a global handler for the whole application
public class GlobalExceptionHandler {

    // This method will specifically handle IllegalArgumentException
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        // Create our custom error response object
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage());
        
        // Return it with a 400 Bad Request status code
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}