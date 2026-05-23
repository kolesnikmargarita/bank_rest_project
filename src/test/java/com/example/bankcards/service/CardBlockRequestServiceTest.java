package com.example.bankcards.service;

import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.CardBlockRequest;
import com.example.bankcards.repository.CardBlockRequestRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class CardBlockRequestServiceTest {

    private final CardBlockRequestRepository repository = mock(CardBlockRequestRepository.class);
    private final CardBlockRequestService service = new CardBlockRequestService(repository);

    @Test
    void createCardBlockRequest_savesCardBlockRequest() {
        Card card = new Card();

        service.createCardBlockRequest(card);

        ArgumentCaptor<CardBlockRequest> captor = ArgumentCaptor.forClass(CardBlockRequest.class);
        verify(repository, times(1)).save(captor.capture());

        CardBlockRequest savedRequest = captor.getValue();
        assertThat(savedRequest.getCard()).isEqualTo(card);
    }
}