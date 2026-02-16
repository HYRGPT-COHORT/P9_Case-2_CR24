package com.example.user.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateUserException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateUserException(DuplicateUserException ex) {
        ErrorResponse body = new ErrorResponse(
                LocalDateTime.now(),
                //409 CONFLICT
                HttpStatus.CONFLICT.value(),
                "Duplicate User",
                ex.getMessage()
        );
        return new ResponseEntity<ErrorResponse>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(NegativeValueFound.class)
    public ResponseEntity<ErrorResponse> handleNegativeValueFound(NegativeValueFound ex) {
        ErrorResponse body = new ErrorResponse(
                LocalDateTime.now(),
                //400 BAD_REQUEST
                HttpStatus.BAD_REQUEST.value(),
                "Invalid Input",
                ex.getMessage()
        );
        return new ResponseEntity<ErrorResponse>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NoUserFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoUserFoundException(NoUserFoundException ex) {
        ErrorResponse body = new ErrorResponse(
                LocalDateTime.now(),
                //404 NOT_FOUND
                HttpStatus.NOT_FOUND.value(),
                "User Not Found",
                ex.getMessage()
        );
        return new ResponseEntity<ErrorResponse>(body, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UnAuthorizedUser.class)
    public ResponseEntity<ErrorResponse> handleUnAuthorizedUser(UnAuthorizedUser ex) {
        ErrorResponse body = new ErrorResponse(
                LocalDateTime.now(),
                //401 UNAUTHORIZED
                HttpStatus.UNAUTHORIZED.value(),
                "Unauthorized",
                ex.getMessage()
        );
        return new ResponseEntity<ErrorResponse>(body, HttpStatus.UNAUTHORIZED);
    }

    // Fallback for any other unhandled exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse body = new ErrorResponse(
                LocalDateTime.now(),
                //500 INTERNAL_SERVER_ERROR
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                ex.getMessage()
        );
        return new ResponseEntity<ErrorResponse>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public static class ErrorResponse {
        private LocalDateTime timestamp;
        private int status;
        private String error;
        private String message;

        public ErrorResponse() { }

        public ErrorResponse(LocalDateTime timestamp, int status, String error, String message) {
            this.timestamp = timestamp;
            this.status = status;
            this.error = error;
            this.message = message;
        }

        public LocalDateTime getTimestamp() { return timestamp; }
        public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

        public int getStatus() { return status; }
        public void setStatus(int status) { this.status = status; }

        public String getError() { return error; }
        public void setError(String error) { this.error = error; }

        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}
