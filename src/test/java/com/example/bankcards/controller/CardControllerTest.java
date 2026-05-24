package com.example.bankcards.controller;

import com.example.bankcards.dto.*;
import com.example.bankcards.facade.CardFacade;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.PageableHandlerMethodArgumentResolver;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class CardControllerTest {

    private MockMvc mockMvc;

    private CardFacade cardFacade;

    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    @BeforeEach
    void setUp() {

        cardFacade = Mockito.mock(CardFacade.class);

        CardController controller = new CardController(cardFacade);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .setCustomArgumentResolvers(
                        new PageableHandlerMethodArgumentResolver()
                )
                .build();
    }

    @Test
    void create_shouldReturnOk() throws Exception {

        CreateCardDto dto = new CreateCardDto();
        dto.setUsername("user");
        dto.setCardNumber("1234123412341234");
        dto.setValidityPeriod(LocalDate.now().plusYears(2));

        when(cardFacade.create(any(CreateCardDto.class)))
                .thenReturn(new CardGetForAdminDto());

        mockMvc.perform(post("/cards")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());

        verify(cardFacade).create(any(CreateCardDto.class));
    }

    @Test
    void delete_shouldReturnNoContent() throws Exception {

        DeleteCardDto dto = new DeleteCardDto();
        dto.setCardNumber("1234123412341234");

        mockMvc.perform(delete("/cards")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNoContent());

        verify(cardFacade).delete(any(DeleteCardDto.class));
    }

    @Test
    void block_shouldReturnOk() throws Exception {

        ChangeCardStatusDto dto = new ChangeCardStatusDto();
        dto.setCardNumber("1234123412341234");

        when(cardFacade.block(any(ChangeCardStatusDto.class)))
                .thenReturn(new CardGetForAdminDto());

        mockMvc.perform(patch("/cards/block")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());

        verify(cardFacade).block(any(ChangeCardStatusDto.class));
    }

    @Test
    void activate_shouldReturnOk() throws Exception {

        ChangeCardStatusDto dto = new ChangeCardStatusDto();
        dto.setCardNumber("1234123412341234");

        when(cardFacade.active(any(ChangeCardStatusDto.class)))
                .thenReturn(new CardGetForAdminDto());

        mockMvc.perform(patch("/cards/active")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());

        verify(cardFacade).active(any(ChangeCardStatusDto.class));
    }

    @Test
    void findMyCards_shouldReturnOk() throws Exception {

        when(cardFacade.findForCurrentUser(eq("1234"), any()))
                .thenReturn(new PageImpl<>(
                        List.of(),
                        PageRequest.of(0, 10),
                        0
                ));

        mockMvc.perform(get("/cards/my_cards")
                        .param("search", "1234")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk());

        verify(cardFacade).findForCurrentUser(eq("1234"), any());
    }

    @Test
    void createBlockRequest_shouldReturnNoContent() throws Exception {

        CreateCardBlockRequestDto dto = new CreateCardBlockRequestDto();
        dto.setCardNumber("1234123412341234");

        mockMvc.perform(post("/cards/block_request")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNoContent());

        verify(cardFacade).createCardBlockRequest(any(CreateCardBlockRequestDto.class));
    }

    @Test
    void transfer_shouldReturnNoContent() throws Exception {

        TransferAttributesDto dto = new TransferAttributesDto();
        dto.setSenderCardNumber("1111222233334444");
        dto.setRecipientCardNumber("5555666677778888");
        dto.setTransferAmount(BigDecimal.TEN);

        mockMvc.perform(patch("/cards/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNoContent());

        verify(cardFacade).transfer(any(TransferAttributesDto.class));
    }

    @Test
    void getBalance_shouldReturnOk() throws Exception {

        when(cardFacade.getBalanceForCurrentUser(any()))
                .thenReturn(new BalanceGetDto());

        mockMvc.perform(get("/cards/balance")
                        .param("cardNumber", "1234"))
                .andExpect(status().isOk());

        verify(cardFacade).getBalanceForCurrentUser(any());
    }
}