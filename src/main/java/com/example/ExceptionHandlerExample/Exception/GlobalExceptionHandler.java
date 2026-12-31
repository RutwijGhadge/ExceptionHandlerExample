package com.example.ExceptionHandlerExample.Exception;

import com.example.ExceptionHandlerExample.Controller.TestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = {TestController.class})
public class GlobalExceptionHandler {

    @ExceptionHandler(ArithmeticException.class)
    public String handleArithmeticException(ArithmeticException e){
        return e.getMessage();
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<String> handleNullPointerException(NullPointerException e){
        return ResponseEntity.unprocessableContent().body(e.getMessage());
    }

    @ExceptionHandler(TestException.class)
    public ResponseEntity<String> handleTestException(TestException e){
        return ResponseEntity.internalServerError().body(e.getMessage());
    }

}
