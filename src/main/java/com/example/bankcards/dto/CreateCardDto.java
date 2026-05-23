package com.example.bankcards.dto;

import com.example.bankcards.entity.User;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateCardDto {

    private String userName;
    private String cardNumber;
    private LocalDate validityPeriod;
}
