package com.example.bankcards.controller;

import com.example.bankcards.dto.*;
import com.example.bankcards.facade.CardFacade;
import com.fasterxml.jackson.databind.ObjectMapper;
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
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class CardControllerTest {

    private MockMvc mockMvc;

    private CardFacade cardFacade;

    private final ObjectMapper objectMapper = new ObjectMapper();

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
    void findAll_shouldReturnCards() throws Exception {

        when(cardFacade.findAll())
                .thenReturn(List.of(new CardGetForAdminDto()));

        mockMvc.perform(get("/cards"))
                .andExpect(status().isOk());
    }

    @Test
    void create_shouldReturnCreatedCard() throws Exception {

        CreateCardDto dto = new CreateCardDto();
        dto.setUserName("user");
        dto.setCardNumber("1234123412341234");

        when(cardFacade.create(any(CreateCardDto.class)))
                .thenReturn(new CardGetForAdminDto());

        mockMvc.perform(post("/cards")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }

    @Test
    void block_shouldReturnBlockedCard() throws Exception {

        ChangeCardStatusDto dto = new ChangeCardStatusDto();
        dto.setCardNumber("1234123412341234");

        when(cardFacade.block(any(ChangeCardStatusDto.class)))
                .thenReturn(new CardGetForAdminDto());

        mockMvc.perform(patch("/cards/block")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }

    @Test
    void active_shouldReturnActivatedCard() throws Exception {

        ChangeCardStatusDto dto = new ChangeCardStatusDto();
        dto.setCardNumber("1234123412341234");

        when(cardFacade.active(any(ChangeCardStatusDto.class)))
                .thenReturn(new CardGetForAdminDto());

        mockMvc.perform(patch("/cards/active")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }

    @Test
    void delete_shouldReturnNoContent() throws Exception {

        DeleteCardDto dto = new DeleteCardDto();
        dto.setCardNumber("1234123412341234");

        mockMvc.perform(delete("/cards")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNoContent());
    }

    @Test
    void findByCurrentUser_shouldReturnPage() throws Exception {

        PageImpl<CardGetForUserDto> page = new PageImpl<>(
                List.of(new CardGetForUserDto()),
                PageRequest.of(0, 10),
                1
        );

        when(cardFacade.findForCurrentUser(eq("1234"), any()))
                .thenReturn(page);

        mockMvc.perform(get("/cards/my_cards")
                        .param("search", "1234")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk());
    }

    @Test
    void createBlockRequest_shouldReturnNoContent() throws Exception {

        CreateCardBlockRequestDto dto = new CreateCardBlockRequestDto();
        dto.setCardNumber("1234123412341234");

        mockMvc.perform(post("/cards/block_request")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNoContent());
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
    }

    @Test
    void getBalanceForCurrentUser_shouldReturnBalance() throws Exception {

        BalanceGetDto balanceDto = new BalanceGetDto();
        balanceDto.setBalance(BigDecimal.valueOf(1000));

        when(cardFacade.getBalanceForCurrentUser(any(AttributesForGetBalanceDto.class)))
                .thenReturn(balanceDto);

        mockMvc.perform(get("/cards/balance")
                        .param("cardNumber", "1234123412341234"))
                .andExpect(status().isOk());
    }
}