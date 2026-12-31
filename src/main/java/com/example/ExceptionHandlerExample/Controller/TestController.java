package com.example.ExceptionHandlerExample.Controller;

import com.example.ExceptionHandlerExample.Exception.TestException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api1")
    public String method1(){
//        try {
//            int a = 1 / 0;
//        } catch (ArithmeticException e) {
//            return e.getClass() + ": " + e.getMessage();
//        }

        int a = 1/0;
        return "hello";
    }

    @GetMapping("/api2")
    public String method2(){
//        try {
//            String a = null;
//            a.length();
//        }catch (NullPointerException e){
//            return e.getClass() + ": "+ e.getMessage();
//        }

        String a = null;
        a.length();
        return "Hi";
    }

    @GetMapping("/api3")
    public String method3() throws TestException {
//        try{
//        throw new TestException("This is an Exception");
//        }catch (Exception e){
//            return e.getClass() + ": "+ e.getMessage();
//        }
      //  return "Hey";

        throw new TestException("This is a Test Exception");
    }

}

//Instead of writing all these try catch block I will add a Global Exception Handler which will take cake of handling all the Exceptions
//use annotation @RestControllerAdvice & @ExceptionHandler(TypeOfExceptionClass.class)
//Multiple controller classes can use the same Global Exception Handler
//We can also configure the response status code of our choice as per the standards by making use of the ResponseEntity
//@RestControllerAdvice : then Global exception handler will work for all the controller classes.
//@RestControllerAdvice(assignableTypes = {TestController.class}) : then the GlobalException Handler will only work for TestController controller