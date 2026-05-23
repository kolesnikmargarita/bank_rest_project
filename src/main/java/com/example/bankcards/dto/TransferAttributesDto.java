package com.example.bankcards.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransferAttributesDto {

    private String senderCardNumber;
    private String recipientCardNumber;
    private BigDecimal transferAmount;
}
