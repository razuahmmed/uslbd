package com.razu.uslbd.exception.advice;

import com.razu.uslbd.exception.NotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.DateTimeException;

/**
 * @author razu ahmmed
 */

@RestControllerAdvice
@ResponseStatus
public class RestExceptionHandler {
    @ResponseBody
    @ExceptionHandler(value = NotFoundException.class)
    public ResponseEntity<String> notFoundException(NotFoundException ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }

    @ResponseBody
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<String> mArgNotValidException(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        return ResponseEntity.status(400).body(msg);
    }

    @ResponseBody
    @ExceptionHandler(value = DateTimeException.class)
    public ResponseEntity<String> dtException(DateTimeException ex) {
        return ResponseEntity.status(400).body(ex.getMessage());
    }
}