package com.example.bankcards.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CardGetForAdminDto {

    private Long id;
    private String number; //todo: mask
    private String owner;
    private LocalDate validityPeriod;
    private String status;
}
