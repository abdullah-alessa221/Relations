package com.example.one_to_one_exercise.Api;

public class ApiException extends RuntimeException{
    public ApiException(String message){
        super(message);
    }
}
