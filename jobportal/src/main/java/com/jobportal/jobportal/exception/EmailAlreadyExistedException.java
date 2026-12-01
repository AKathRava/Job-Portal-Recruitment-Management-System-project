package com.jobportal.jobportal.exception;

public class EmailAlreadyExistedException extends Exception{

    public EmailAlreadyExistedException(String message){
        super(message);
    }
}
