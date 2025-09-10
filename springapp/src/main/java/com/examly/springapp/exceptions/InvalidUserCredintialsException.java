package com.examly.springapp.exceptions;

public class InvalidUserCredintialsException extends Exception{
    public InvalidUserCredintialsException(String message){
        super(message);
    }
}
