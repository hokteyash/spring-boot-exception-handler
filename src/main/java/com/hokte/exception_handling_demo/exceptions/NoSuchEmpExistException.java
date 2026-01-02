package com.hokte.exception_handling_demo.exceptions;

public class NoSuchEmpExistException extends RuntimeException {
    public NoSuchEmpExistException(String message) {
        super(message);
    }
}
