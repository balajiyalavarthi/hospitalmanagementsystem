package com.codegnan.exception;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HospitalGlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(HospitalGlobalExceptionHandler.class);

    // Doctor exception
    @ExceptionHandler(InvalidDoctorIdException.class)
    public ResponseEntity<ErroAPI> handleInvalidDoctorId(InvalidDoctorIdException ex) {
        log.error("InvalidDoctorIdException : {}", ex.getMessage());

        ErroAPI error = new ErroAPI();
        error.setLocalDateTime(LocalDateTime.now());
        error.setMessage(ex.getMessage());
        error.setError("Doctor Not Found");
        error.setStatus(HttpStatus.NOT_FOUND.getReasonPhrase());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // Patient exception
    @ExceptionHandler(InvalidPatientIdException.class)
    public ResponseEntity<ErroAPI> handleInvalidPatientId(InvalidPatientIdException ex) {
        log.error("InvalidPatientIdException : {}", ex.getMessage());

        ErroAPI error = new ErroAPI();
        error.setLocalDateTime(LocalDateTime.now());
        error.setMessage(ex.getMessage());
        error.setError("Patient Not Found");
        error.setStatus(HttpStatus.NOT_FOUND.getReasonPhrase());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // Visit exception
    @ExceptionHandler(InvalidVisitIdException.class)
    public ResponseEntity<ErroAPI> handleVisitPatientId(InvalidVisitIdException ex) {
        log.error("InvalidVisitIdException : {}", ex.getMessage());

        ErroAPI error = new ErroAPI();
        error.setLocalDateTime(LocalDateTime.now());
        error.setMessage(ex.getMessage());
        error.setError("Visit Not Found");
        error.setStatus(HttpStatus.NOT_FOUND.getReasonPhrase());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // Invalid Date format exception
    @ExceptionHandler(InvalidDateFormatException.class)
    public ResponseEntity<ErroAPI> handleInvalidDateFormatException(InvalidDateFormatException ex) {
        log.error("InvalidDateFormatException : {}", ex.getMessage());

        ErroAPI error = new ErroAPI();
        error.setLocalDateTime(LocalDateTime.now());
        error.setMessage(ex.getMessage());
        error.setError("Invalid Date Format Exception");
        error.setStatus(HttpStatus.BAD_REQUEST.getReasonPhrase());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // Validation errors (e.g. @Valid failures)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroAPI> handleValidationErrors(MethodArgumentNotValidException ex) {

        String errors = ex.getBindingResult()
                          .getFieldErrors()
                          .stream()
                          .map(err -> err.getField() + ": " + err.getDefaultMessage())
                          .collect(Collectors.joining(", "));

        log.error("Validation failed: {}", errors);

        ErroAPI error = new ErroAPI();
        error.setLocalDateTime(LocalDateTime.now());
        error.setMessage(errors);
        error.setError("Validation Error");
        error.setStatus(HttpStatus.BAD_REQUEST.getReasonPhrase());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
    
    //
    
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroAPI> handleMalFormedJson(HttpMessageNotReadableException ex){
    	log.error("Mal Formed Json Request : {}", ex.getMessage());

        ErroAPI error = new ErroAPI();
        error.setLocalDateTime(LocalDateTime.now());
        error.setMessage("Mal Formed Json Request");
        error.setError("Invalid Input");
        error.setStatus(HttpStatus.BAD_REQUEST.getReasonPhrase());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroAPI> handleGeneralErros(Exception ex){
    	log.error("Internal server error : {}", ex.getMessage());

        ErroAPI error = new ErroAPI();
        error.setLocalDateTime(LocalDateTime.now());
        error.setMessage(ex.getMessage());
        error.setError("unexpected error");
        error.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
