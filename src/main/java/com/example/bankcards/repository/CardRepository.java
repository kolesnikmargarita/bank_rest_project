package com.example.bankcards.repository;

import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.Status;
import com.example.bankcards.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long> {

    Optional<Card> findByNumber(String cardNumber);

    Page<Card> findAllByOwner(User user, Pageable pageable);

    Optional<Card> findByNumberAndOwnerAndStatus(String cardNumber, User currentUser, Status activatedStatus);

    Optional<Card> findByNumberAndStatus(String cardNumber, Status status);

    List<Card> findAllByStatusNotAndValidityPeriodBefore(Status status, LocalDate date);

    Page<Card> findByOwnerAndNumberEndingWith(User user, String lastNumbers, Pageable pageable);

    Optional<Card> findByOwnerAndStatusAndNumberEndingWith(User user, Status status, String cardNumber);
}
