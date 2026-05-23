package com.example.bankcards.facade;

import com.example.bankcards.dto.*;
import com.example.bankcards.mapper.CardMapper;
import com.example.bankcards.entity.Card;
import com.example.bankcards.service.CardBlockRequestService;
import com.example.bankcards.service.CardService;
import com.example.bankcards.service.StatusService;
import com.example.bankcards.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CardFacade {

    private final CardService cardService;
    private final UserService userService;
    private final StatusService statusService;
    private final CardBlockRequestService cardBlockRequestService;

    private static final String ACTIVATED_STATUS = "activated";
    private static final String BLOCKED_STATUS = "blocked";
    private static final String EXPIRED_STATUS = "expired";

    @Transactional(readOnly = true)
    public List<CardGetForAdminDto> findAll() {
        List<Card> cards = cardService.findAll();

        return cards.stream().map(CardMapper::toGetForAdminDto).toList();
    }

    public CardGetForAdminDto create(CreateCardDto dto) {
        Card newCard = cardService.create(
                userService.findByUsername(dto.getUserName()),
                formatCardNumber(dto.getCardNumber()),
                dto.getValidityPeriod(),
                statusService.findByName(BLOCKED_STATUS)
        );

        return CardMapper.toGetForAdminDto(newCard);
    }

    @Transactional
    public CardGetForAdminDto block(ChangeCardStatusDto dto) {
        Card card = cardService.changeStatus(
                formatCardNumber(dto.getCardNumber()),
                statusService.findByName(ACTIVATED_STATUS),
                statusService.findByName(BLOCKED_STATUS)
        );

        return CardMapper.toGetForAdminDto(card);
    }

    @Transactional
    public CardGetForAdminDto active(ChangeCardStatusDto dto) {
        Card card = cardService.changeStatus(
                formatCardNumber(dto.getCardNumber()),
                statusService.findByName(BLOCKED_STATUS),
                statusService.findByName(ACTIVATED_STATUS)
        );

        return CardMapper.toGetForAdminDto(card);
    }

    @Transactional
    public void delete(DeleteCardDto dto) {
        cardService.delete(formatCardNumber(dto.getCardNumber()));
    }

    @Transactional(readOnly = true)
    public Page<CardGetForUserDto> findForCurrentUser(String search, Pageable pageable) {

        Page<Card> cards;

        if (search == null || search.isBlank()) {
            cards = cardService.findByOwner(userService.getCurrentUser(), pageable);
        } else {
            cards = cardService.findByOwnerAndNumberEndingWith(userService.getCurrentUser(), search, pageable);
        }

        return cards.map(CardMapper::toGetForUserDto);
    }

    @Transactional(readOnly = true)
    public BalanceGetDto getBalanceForCurrentUser(AttributesForGetBalanceDto dto) {
        Card card = cardService.findByNumberAndOwnerAndStatus(
                formatCardNumber(dto.getCardNumber()),
                userService.getCurrentUser(),
                statusService.findByName(ACTIVATED_STATUS)
        );

        return CardMapper.toBalanceGetDto(card);
    }

    @Transactional
    public void transfer(TransferAttributesDto dto) {
        cardService.transfer(
                dto.getTransferAmount(),
                formatCardNumber(dto.getSenderCardNumber()),
                formatCardNumber(dto.getRecipientCardNumber()),
                statusService.findByName(ACTIVATED_STATUS),
                userService.getCurrentUser()
                );
    }

    @Transactional
    public void createCardBlockRequest(CreateCardBlockRequestDto dto) {
        Card card = cardService.findByNumberAndOwnerAndStatus(
                formatCardNumber(dto.getCardNumber()),
                userService.getCurrentUser(),
                statusService.findByName(ACTIVATED_STATUS)
        );

        cardBlockRequestService.createCardBlockRequest(card);
    }

    @Transactional
    @Scheduled(cron = "0 0 0 * * ?")
    public void expireCards() {
        cardService.checkExpiredCards(statusService.findByName(EXPIRED_STATUS));
    }

    private String formatCardNumber(String cardNumber) {
        return cardNumber.replace(" ", "").replace("-", "");
    }
}
