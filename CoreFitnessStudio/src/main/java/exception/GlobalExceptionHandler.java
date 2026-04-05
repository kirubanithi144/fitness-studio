package com.corefitness.exception;

import com.corefitness.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ApiResponse> handleExists(UserAlreadyExistsException ex) {
        return new ResponseEntity<>(new ApiResponse("error", ex.getMessage()), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleOthers(Exception ex) {
        return new ResponseEntity<>(new ApiResponse("error", "Internal server error"), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
