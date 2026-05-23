package com.example.bankcards.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CardGetForUserDto {

    private Long id;
    private String number; //todo: mask
    private String owner;
    private LocalDate validityPeriod;
    private String status;
    private BigDecimal balance;
}
