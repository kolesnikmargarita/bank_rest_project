package com.example.bankcards.service;

import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.Status;
import com.example.bankcards.entity.StatusEnum;
import com.example.bankcards.entity.User;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TestDataFactory {

    public static User createUser(Long id, String username) {
        User user = new User();
        user.setId(id);
        user.setUsername(username);
        user.setPassword("password");
        return user;
    }

    public static Status createStatus(Long id, String name) {
        Status status = new Status();
        status.setId(id);
        status.setName(StatusEnum.valueOf(name));
        return status;
    }

    public static Card createDefaultCard() {
        User user = createUser(1L, StatusEnum.ACTIVATED.name());
        Status status = createStatus(1L, StatusEnum.ACTIVATED.name());
        return createCard("1111222233334444", user, status, BigDecimal.ZERO, LocalDate.now().plusYears(1));
    }

    public static Card createCard(String cardNumber, User owner, Status status, BigDecimal balance, LocalDate validityPeriod) {
        Card card = new Card();
        card.setId(1L);
        card.setNumber(cardNumber);
        card.setOwner(owner);
        card.setStatus(status);
        card.setBalance(balance.setScale(2, BigDecimal.ROUND_HALF_UP));
        card.setValidityPeriod(validityPeriod);
        return card;
    }
}