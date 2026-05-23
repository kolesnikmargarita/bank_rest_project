package com.example.bankcards.exception;

public class TransferAmountLessThanMinimumException extends RuntimeException {

    public TransferAmountLessThanMinimumException(String message) {
        super(message);
    }
}
