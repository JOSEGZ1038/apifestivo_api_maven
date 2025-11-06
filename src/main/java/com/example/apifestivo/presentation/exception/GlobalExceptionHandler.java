package com.example.apifestivo.presentation.exception;

import com.example.apifestivo.presentation.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<ErrorResponse> handleIllegalArgumentException(
                        IllegalArgumentException ex, WebRequest request) {

                ErrorResponse errorResponse = new ErrorResponse(
                                "BAD_REQUEST",
                                ex.getMessage(),
                                HttpStatus.BAD_REQUEST.value());

                return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<ErrorResponse> handleGeneralException(
                        Exception ex, WebRequest request) {

                ErrorResponse errorResponse = new ErrorResponse(
                                "INTERNAL_SERVER_ERROR",
                                "Ha ocurrido un error interno del servidor",
                                HttpStatus.INTERNAL_SERVER_ERROR.value());

                return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        @ExceptionHandler(RuntimeException.class)
        public ResponseEntity<ErrorResponse> handleRuntimeException(
                        RuntimeException ex, WebRequest request) {

                if (ex.getMessage() != null && ex.getMessage().contains("No se encontró")) {
                        ErrorResponse errorResponse = new ErrorResponse(
                                        "NOT_FOUND",
                                        ex.getMessage(),
                                        HttpStatus.NOT_FOUND.value());
                        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
                }

                ErrorResponse errorResponse = new ErrorResponse(
                                "INTERNAL_SERVER_ERROR",
                                "Ha ocurrido un error durante el procesamiento",
                                HttpStatus.INTERNAL_SERVER_ERROR.value());

                return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
}