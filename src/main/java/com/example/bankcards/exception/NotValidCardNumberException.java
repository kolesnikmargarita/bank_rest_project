package com.example.bankcards.exception;

public class NotValidCardNumberException extends RuntimeException {

    public NotValidCardNumberException(String message) {
        super(message);
    }
}
