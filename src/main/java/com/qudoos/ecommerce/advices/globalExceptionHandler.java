package com.qudoos.ecommerce.advices;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.qudoos.ecommerce.utils.ApiError;

@ControllerAdvice
public class globalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> exceptionHandle(Exception ex){
        ApiError apiError=new ApiError(false,ex.getMessage().toString());
        return ResponseEntity.ok(apiError);
    }
}