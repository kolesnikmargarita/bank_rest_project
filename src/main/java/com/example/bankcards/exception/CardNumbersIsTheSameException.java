package com.example.bankcards.exception;

public class CardNumbersIsTheSameException extends RuntimeException {

    public CardNumbersIsTheSameException(String message) {
        super(message);
    }
}
