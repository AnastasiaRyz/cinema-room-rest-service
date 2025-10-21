package io.github.cinema.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(SeatOutOfBoundsException.class)
    public ResponseEntity<ErrorResponse> handleOutOfBounds(SeatOutOfBoundsException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(SeatAlreadyPurchasedException.class)
    public ResponseEntity<ErrorResponse> handleAlreadyPurchased(SeatAlreadyPurchasedException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage()));
    }
}
