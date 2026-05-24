package com.example.bankcards.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CreateCardBlockRequestDto {

    @NotBlank(message = Static.CARD_NUMBER_EMPTY_MESSAGE)
    @Pattern(regexp = Static.CARD_NUMBER_REGEX, message = Static.CARD_NUMBER_LENGTH_MESSAGE)
    private String cardNumber;
}
