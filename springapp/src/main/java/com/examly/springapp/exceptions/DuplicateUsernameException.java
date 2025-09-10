package com.examly.springapp.exceptions;

public class DuplicateUsernameException extends Exception{
    public DuplicateUsernameException(String msg)
    {
        super(msg);
    }
    
}
