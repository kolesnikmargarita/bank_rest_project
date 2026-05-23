package com.example.bankcards.exception;

public class CardNotEmptyException extends RuntimeException {

    public CardNotEmptyException (String message) {
        super(message);
    }
}
