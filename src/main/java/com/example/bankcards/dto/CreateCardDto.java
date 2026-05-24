package com.example.bankcards.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateCardDto {

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = Static.CARD_NUMBER_EMPTY_MESSAGE)
    @Pattern(regexp = Static.CARD_NUMBER_REGEX, message = Static.CARD_NUMBER_LENGTH_MESSAGE)
    private String cardNumber;

    @NotNull(message = "Validity period is required")
    @Future(message = "Card must have future expiration date")
    private LocalDate validityPeriod;
}
