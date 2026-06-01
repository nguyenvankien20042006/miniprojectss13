package com.example.miniproject.exception;

import com.example.miniproject.model.dto.response.ApiDataResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiDataResponse<String>> handleException(RuntimeException ex) {
        log.error(ex.getMessage());
        return new ResponseEntity<>(new ApiDataResponse<>(false, ex.getMessage(), null, null, HttpStatus.NOT_FOUND), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiDataResponse<Map<String, String>>> handleException(MethodArgumentNotValidException ex) {
        log.error("Lỗi đầu vào");
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
        return new ResponseEntity<>(new ApiDataResponse<>(false, "Lỗi đầu vào", null, errors, HttpStatus.BAD_REQUEST), HttpStatus.BAD_REQUEST);
    }
}
