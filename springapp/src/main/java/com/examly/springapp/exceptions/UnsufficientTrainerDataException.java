package com.examly.springapp.exceptions;

public class UnsufficientTrainerDataException extends Exception{
    public UnsufficientTrainerDataException(String message){
        super(message);
    }
}
