package com.example.bankcards.util;

public class MaskUtils {

    public static String maskCardNumber(String cardNumber) {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
