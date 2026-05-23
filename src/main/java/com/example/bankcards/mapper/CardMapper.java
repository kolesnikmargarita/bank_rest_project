package com.example.bankcards.mapper;

import com.example.bankcards.dto.BalanceGetDto;
import com.example.bankcards.dto.CardGetForAdminDto;
import com.example.bankcards.dto.CardGetForUserDto;
import com.example.bankcards.entity.Card;

public class CardMapper {


    public static CardGetForAdminDto toGetForAdminDto(Card entity) {
        CardGetForAdminDto dto = new CardGetForAdminDto();

        dto.setId(entity.getId());
        dto.setOwner(entity.getOwner().getName());
        dto.setNumber(encodeCardNumber(entity.getNumber()));
        dto.setStatus(entity.getStatus().getName());
        dto.setValidityPeriod(entity.getValidityPeriod());

        return dto;
    }

    public static CardGetForUserDto toGetForUserDto(Card entity) {
        CardGetForUserDto dto = new CardGetForUserDto();

        dto.setId(entity.getId());
        dto.setNumber(encodeCardNumber(entity.getNumber()));
        dto.setOwner(entity.getOwner().getName());
        dto.setValidityPeriod(entity.getValidityPeriod());
        dto.setStatus(entity.getStatus().getName());
        dto.setBalance(entity.getBalance());

        return dto;
    }

    public static BalanceGetDto toBalanceGetDto(Card entity) {
        BalanceGetDto dto = new BalanceGetDto();

        dto.setBalance(entity.getBalance());

        return dto;
    }

    public static String encodeCardNumber(String cardNumber) {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
