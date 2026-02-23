package com.clinic.clinic_system.exceptions;


public class LoginFailedException extends RuntimeException {
    public LoginFailedException(String message) {
        super(message);
    }
}