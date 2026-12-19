package com.recipe.app.exception;


public class APIResposne {

    private  String message;
    private Object object;
    private boolean status;

    public APIResposne(String message, Object object, boolean status) {
        this.message = message;
        this.object = object;
        this.status = status;
    }

    public APIResposne() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getObject() {
        return object;
    }

    public void setObject(Object object) {
        this.object = object;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}

/*

Generalized response with message.

status:
message:
Object:


 */