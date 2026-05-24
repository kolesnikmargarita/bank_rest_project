package com.example.bankcards.dto;

import com.example.bankcards.entity.StatusEnum;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CardGetForUserDto {

    private Long id;
    private String number;
    private String owner;
    private LocalDate validityPeriod;
    private StatusEnum status;
    private BigDecimal balance;
}
