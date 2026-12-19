package com.recipe.app.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;

public class APIException extends RuntimeException {
    String message;

    public APIException(){

    }
    public APIException(String message){
        super(message);
    }

}
