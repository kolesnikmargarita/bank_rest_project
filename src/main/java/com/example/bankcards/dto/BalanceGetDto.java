package com.example.bankcards.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BalanceGetDto {

    private BigDecimal balance;
}
