package com.example.bankcards.service;

import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.Status;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.*;
import com.example.bankcards.repository.CardRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;

    private static final int MIN_VALIDATE_PERIOD = 1;
    private static final String CARD_NUMBER_REGEX = "\\d{16}";
    private static final String CARD_NUMBER_SEARCH_REGEX = "\\d{4}";
    private static final int SCALE = 2;
    private static final BigDecimal MIN_TRANSFER_AMOUNT = normalizeAmount(BigDecimal.ONE);

    public List<Card> findAll() {
        return cardRepository.findAll();
    }

    public Card create(User owner, String cardNumber, LocalDate validatePeriod, Status status) {
        Card card = new Card();

        if(!cardNumber.matches(CARD_NUMBER_REGEX)) {
            throw new NotValidCardNumberException("Not valid card number");
        }
        if (validatePeriod.isBefore(LocalDate.now().plusYears(MIN_VALIDATE_PERIOD))) {
            throw new IncorrectCardValidatePeriodException("Validate period of card can't be less then 1 year");
        }
        card.setBalance(normalizeAmount(BigDecimal.ZERO));
        card.setStatus(status);
        card.setOwner(owner);
        card.setNumber(cardNumber);
        card.setValidityPeriod(validatePeriod);

        return cardRepository.save(card);
    }

    public Card changeStatus(String cardNumber, Status currentStatus, Status newStatus) {

        Card card = findByNumberAndStatus(cardNumber, currentStatus);
        card.setStatus(newStatus);

        return cardRepository.save(card);
    }

    public void delete(String cardNumber) {
        Card card = findByNumber(cardNumber);
        if(card.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new CardNotEmptyException("Card not empty");
        }
        cardRepository.deleteById(card.getId());
    }

    public Page<Card> findByOwner(User currentUser, Pageable pageable) {
        return cardRepository.findAllByOwner(currentUser, pageable);
    }


    public void transfer(BigDecimal transferAmount,
                         String senderCardNumber,
                         String recipientCardNumber,
                         Status activeStatus,
                         User currentUser
    ) {
        if(senderCardNumber.equals(recipientCardNumber)) {
            throw new CardNumbersIsTheSameException("Sender card number and recipient card number should be different");
        }
        if(transferAmount.compareTo(MIN_TRANSFER_AMOUNT) < 0) {
            throw new TransferAmountLessThanMinimumException("Amount can't be less than " + MIN_TRANSFER_AMOUNT);
        }

        Card senderCard = findByNumberAndOwnerAndStatus(senderCardNumber, currentUser, activeStatus);
        Card recipientCard = findByNumberAndOwnerAndStatus(recipientCardNumber, currentUser, activeStatus);

        BigDecimal senderCardBalance = senderCard.getBalance();
        BigDecimal recipientCardBalance = recipientCard.getBalance();

        if(transferAmount.compareTo(senderCardBalance) > 0) {
            throw new NotEnoughMoneyException("Not enough money");
        }

        senderCard.setBalance(normalizeAmount(senderCardBalance.subtract(transferAmount)));
        recipientCard.setBalance(normalizeAmount(recipientCardBalance.add(transferAmount)));

        cardRepository.save(senderCard);
        cardRepository.save(recipientCard);
    }

    public Card findByNumber(String cardNumber) {
        return cardRepository.findByNumber(cardNumber)
                .orElseThrow(() -> new EntityNotFoundException("Card not found"));
    }

    public Card findByNumberAndOwnerAndStatus(String cardNumber, User user, Status status) {
        return cardRepository.findByNumberAndOwnerAndStatus(cardNumber, user, status)
                .orElseThrow(() -> new EntityNotFoundException("Card not found"));
    }

    public Card findByNumberAndStatus(String cardNumber, Status status) {
        return cardRepository.findByNumberAndStatus(cardNumber, status)
                .orElseThrow(() -> new EntityNotFoundException("Card not found"));
    }

    public void checkExpiredCards(Status expiredStatus) {
        List<Card> expiredCards = cardRepository.findAllByStatusNotAndValidityPeriodBefore(expiredStatus, LocalDate.now());

        expiredCards.forEach(card -> card.setStatus(expiredStatus));
        cardRepository.saveAll(expiredCards);
    }

    private static BigDecimal normalizeAmount(BigDecimal amount) {
        return amount.setScale(SCALE, RoundingMode.HALF_UP);
    }

    public Page<Card> findByOwnerAndNumberEndingWith(User currentUser, String search, Pageable pageable) {
        if(!search.matches(CARD_NUMBER_SEARCH_REGEX)) {
            throw new InvalidSearchStringException("Search string should include only 4 numbers");
        }
        return cardRepository.findByOwnerAndNumberEndingWith(currentUser, search,pageable);
    }
}
