package com.example.bankcards.service;

import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.CardBlockRequest;
import com.example.bankcards.repository.CardBlockRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CardBlockRequestService {

    private final CardBlockRequestRepository cardBlockRequestRepository;

    public void createCardBlockRequest(Card card) {
        CardBlockRequest cardBlockRequest = new CardBlockRequest();
        cardBlockRequest.setCard(card);

        cardBlockRequestRepository.save(cardBlockRequest);
    }
}
