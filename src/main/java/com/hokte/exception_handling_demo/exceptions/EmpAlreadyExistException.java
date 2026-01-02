package com.hokte.exception_handling_demo.exceptions;

public class EmpAlreadyExistException extends RuntimeException{
    public EmpAlreadyExistException(String message) {
        super(message);
    }
}
