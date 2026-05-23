package com.example.bankcards.service;

import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.Status;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.*;
import com.example.bankcards.repository.CardRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CardServiceTest {

    @Mock
    private CardRepository cardRepository;

    @InjectMocks
    private CardService cardService;

    private User user;
    private Status activeStatus;
    private Status blockedStatus;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);

        activeStatus = new Status();
        activeStatus.setId(1L);

        blockedStatus = new Status();
        blockedStatus.setId(2L);
    }

    @Test
    void findAll_shouldReturnAllCards() {
        List<Card> cards = List.of(new Card(), new Card());

        when(cardRepository.findAll()).thenReturn(cards);

        List<Card> result = cardService.findAll();

        assertThat(result).hasSize(2);
        verify(cardRepository).findAll();
    }

    @Test
    void create_shouldCreateCard() {
        Card savedCard = new Card();

        when(cardRepository.save(any(Card.class))).thenReturn(savedCard);

        Card result = cardService.create(
                user,
                "1234123412341234",
                LocalDate.now().plusYears(2),
                activeStatus
        );

        assertThat(result).isEqualTo(savedCard);

        ArgumentCaptor<Card> captor = ArgumentCaptor.forClass(Card.class);

        verify(cardRepository).save(captor.capture());

        Card card = captor.getValue();

        assertThat(card.getOwner()).isEqualTo(user);
        assertThat(card.getStatus()).isEqualTo(activeStatus);
        assertThat(card.getNumber()).isEqualTo("1234123412341234");
        assertThat(card.getBalance()).isEqualByComparingTo("0.00");
    }

    @Test
    void create_shouldThrowException_whenCardNumberInvalid() {
        assertThatThrownBy(() ->
                cardService.create(
                        user,
                        "123",
                        LocalDate.now().plusYears(2),
                        activeStatus
                )
        ).isInstanceOf(NotValidCardNumberException.class);

        verify(cardRepository, never()).save(any());
    }

    @Test
    void create_shouldThrowException_whenValidatePeriodInvalid() {
        assertThatThrownBy(() ->
                cardService.create(
                        user,
                        "1234123412341234",
                        LocalDate.now(),
                        activeStatus
                )
        ).isInstanceOf(IncorrectCardValidatePeriodException.class);

        verify(cardRepository, never()).save(any());
    }

    @Test
    void changeStatus_shouldChangeStatus() {
        Card card = new Card();
        card.setStatus(activeStatus);

        when(cardRepository.findByNumberAndStatus(
                "1234123412341234",
                activeStatus
        )).thenReturn(Optional.of(card));

        when(cardRepository.save(card)).thenReturn(card);

        Card result = cardService.changeStatus(
                "1234123412341234",
                activeStatus,
                blockedStatus
        );

        assertThat(result.getStatus()).isEqualTo(blockedStatus);
    }

    @Test
    void delete_shouldDeleteCard() {
        Card card = new Card();
        card.setId(1L);
        card.setBalance(BigDecimal.ZERO);

        when(cardRepository.findByNumber("1234123412341234"))
                .thenReturn(Optional.of(card));

        cardService.delete("1234123412341234");

        verify(cardRepository).deleteById(1L);
    }

    @Test
    void delete_shouldThrowException_whenBalanceNotZero() {
        Card card = new Card();
        card.setBalance(BigDecimal.TEN);

        when(cardRepository.findByNumber("1234123412341234"))
                .thenReturn(Optional.of(card));

        assertThatThrownBy(() ->
                cardService.delete("1234123412341234")
        ).isInstanceOf(CardNotEmptyException.class);

        verify(cardRepository, never()).deleteById(any());
    }

    @Test
    void findByOwner_shouldReturnPage() {
        Pageable pageable = PageRequest.of(0, 10);

        Page<Card> page = new PageImpl<>(List.of(new Card()));

        when(cardRepository.findAllByOwner(user, pageable))
                .thenReturn(page);

        Page<Card> result = cardService.findByOwner(user, pageable);

        assertThat(result.getContent()).hasSize(1);
    }

    @Test
    void transfer_shouldTransferMoney() {
        Card sender = new Card();
        sender.setBalance(new BigDecimal("100.00"));

        Card recipient = new Card();
        recipient.setBalance(new BigDecimal("50.00"));

        when(cardRepository.findByNumberAndOwnerAndStatus(
                "1111222233334444",
                user,
                activeStatus
        )).thenReturn(Optional.of(sender));

        when(cardRepository.findByNumberAndOwnerAndStatus(
                "5555666677778888",
                user,
                activeStatus
        )).thenReturn(Optional.of(recipient));

        cardService.transfer(
                new BigDecimal("25"),
                "1111222233334444",
                "5555666677778888",
                activeStatus,
                user
        );

        assertThat(sender.getBalance())
                .isEqualByComparingTo("75.00");

        assertThat(recipient.getBalance())
                .isEqualByComparingTo("75.00");

        verify(cardRepository, times(2)).save(any(Card.class));
    }

    @Test
    void transfer_shouldThrowException_whenCardsEqual() {
        assertThatThrownBy(() ->
                cardService.transfer(
                        BigDecimal.TEN,
                        "1111",
                        "1111",
                        activeStatus,
                        user
                )
        ).isInstanceOf(CardNumbersIsTheSameException.class);
    }

    @Test
    void transfer_shouldThrowException_whenAmountTooSmall() {
        assertThatThrownBy(() ->
                cardService.transfer(
                        BigDecimal.ZERO,
                        "1111",
                        "2222",
                        activeStatus,
                        user
                )
        ).isInstanceOf(TransferAmountLessThanMinimumException.class);
    }

    @Test
    void transfer_shouldThrowException_whenNotEnoughMoney() {
        Card sender = new Card();
        sender.setBalance(new BigDecimal("10"));

        Card recipient = new Card();
        recipient.setBalance(BigDecimal.ZERO);

        when(cardRepository.findByNumberAndOwnerAndStatus(
                "1111",
                user,
                activeStatus
        )).thenReturn(Optional.of(sender));

        when(cardRepository.findByNumberAndOwnerAndStatus(
                "2222",
                user,
                activeStatus
        )).thenReturn(Optional.of(recipient));

        assertThatThrownBy(() ->
                cardService.transfer(
                        new BigDecimal("100"),
                        "1111",
                        "2222",
                        activeStatus,
                        user
                )
        ).isInstanceOf(NotEnoughMoneyException.class);
    }

    @Test
    void findByNumber_shouldReturnCard() {
        Card card = new Card();

        when(cardRepository.findByNumber("1234"))
                .thenReturn(Optional.of(card));

        Card result = cardService.findByNumber("1234");

        assertThat(result).isEqualTo(card);
    }

    @Test
    void findByNumber_shouldThrowException() {
        when(cardRepository.findByNumber("1234"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                cardService.findByNumber("1234")
        ).isInstanceOf(EntityNotFoundException.class);
    }

    @Test
    void checkExpiredCards_shouldExpireCards() {
        Card card = new Card();
        card.setStatus(activeStatus);

        List<Card> cards = List.of(card);

        when(cardRepository.findAllByStatusNotAndValidityPeriodBefore(
                blockedStatus,
                LocalDate.now()
        )).thenReturn(cards);

        cardService.checkExpiredCards(blockedStatus);

        assertThat(card.getStatus()).isEqualTo(blockedStatus);

        verify(cardRepository).saveAll(cards);
    }

    @Test
    void findByOwnerAndNumberEndingWith_shouldReturnPage() {
        Pageable pageable = PageRequest.of(0, 10);

        Page<Card> page = new PageImpl<>(List.of(new Card()));

        when(cardRepository.findByOwnerAndNumberEndingWith(
                user,
                "1234",
                pageable
        )).thenReturn(page);

        Page<Card> result = cardService.findByOwnerAndNumberEndingWith(
                user,
                "1234",
                pageable
        );

        assertThat(result.getContent()).hasSize(1);
    }

    @Test
    void findByOwnerAndNumberEndingWith_shouldThrowException() {
        Pageable pageable = PageRequest.of(0, 10);

        assertThatThrownBy(() ->
                cardService.findByOwnerAndNumberEndingWith(
                        user,
                        "12ab",
                        pageable
                )
        ).isInstanceOf(InvalidSearchStringException.class);
    }
}