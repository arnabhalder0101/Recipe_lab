package com.recipe.app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(APIException.class)
    public ResponseEntity<APIResposne> myAPIException(APIException e){
        APIResposne apiResposne = new APIResposne(e.getMessage(), null, false);

        return new ResponseEntity<>(apiResposne, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> myMethodArgumentNotValidException(MethodArgumentNotValidException e){

        System.out.println("\n\nERROR:: \n\n"+e);
        Map<String, String> response = new HashMap<>();

        e.getBindingResult().getAllErrors().forEach(err ->{

            String fieldName =((FieldError) err).getField();
            String msg = err.getDefaultMessage();


            response.put(fieldName, msg);
            response.put("error_code", err.getCode());
        });


        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
