package com.ra.exception;

public class HttpNotFound extends RuntimeException{
    public HttpNotFound(String message){
        super(message);
    }
}
