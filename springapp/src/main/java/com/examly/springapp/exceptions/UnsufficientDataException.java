package com.examly.springapp.exceptions;

public class UnsufficientDataException extends Exception{
    public UnsufficientDataException(String msg)
    {
        super(msg);
    }
    
}
