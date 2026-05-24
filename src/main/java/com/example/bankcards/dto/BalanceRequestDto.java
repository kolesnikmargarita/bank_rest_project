package com.example.bankcards.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class BalanceRequestDto {

    @NotBlank(message = Static.CARD_NUMBER_EMPTY_MESSAGE)
    @Pattern(regexp = Static.CARD_NUMBER_SEARCH_REGEX, message = Static.CARD_NUMBER_SEARCH_LENGTH_MESSAGE)
    private String cardNumber;
}
