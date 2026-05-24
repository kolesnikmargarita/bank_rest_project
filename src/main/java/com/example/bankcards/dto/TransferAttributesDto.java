package com.example.bankcards.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransferAttributesDto {

    @NotBlank(message = "Sender card number is required")
    @Pattern(regexp = Static.CARD_NUMBER_REGEX, message = Static.CARD_NUMBER_LENGTH_MESSAGE)
    private String senderCardNumber;

    @NotBlank(message = "Recipient card number is required")
    @Pattern(regexp = Static.CARD_NUMBER_REGEX, message = Static.CARD_NUMBER_LENGTH_MESSAGE)
    private String recipientCardNumber;

    @NotNull(message = "Transfer amount is required")
    @Positive(message = "Transfer amount must be positive")
    private BigDecimal transferAmount;
}
