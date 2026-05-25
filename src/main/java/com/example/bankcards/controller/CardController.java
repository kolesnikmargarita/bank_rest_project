package com.example.bankcards.controller;

import com.example.bankcards.controller.openapi.CardOpenApi;
import com.example.bankcards.dto.*;
import com.example.bankcards.facade.CardFacade;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
//@SecurityRequirement(name = "bearerAuth")
@EnableMethodSecurity
@RequiredArgsConstructor
public class CardController implements CardOpenApi {

    private final CardFacade cardFacade;

    @Override
    @GetMapping
    public List<CardGetForAdminDto> findAll() {
        return cardFacade.findAll();
    }

    @Override
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public CardGetForAdminDto create(@Valid @RequestBody CreateCardDto dto) {
        return cardFacade.create(dto);
    }

    @Override
    @PatchMapping("/block")
    @PreAuthorize("hasRole('ADMIN')")
    public CardGetForAdminDto block(@Valid @RequestBody ChangeCardStatusDto dto) {
        return cardFacade.block(dto);
    }

    @Override
    @PatchMapping("/active")
    @PreAuthorize("hasRole('ADMIN')")
    public CardGetForAdminDto active(@Valid @RequestBody ChangeCardStatusDto dto) {
        return cardFacade.active(dto);
    }

    @Override
    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@Valid @RequestBody DeleteCardDto dto) {
        cardFacade.delete(dto);
    }

    @Override
    @GetMapping("/my_cards")
    public Page<CardGetForUserDto> findByCurrentUser(@RequestParam(required = false) String search, Pageable pageable) {
        return cardFacade.findForCurrentUser(search, pageable);
    }

    @Override
    @PostMapping("/block_request")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void createBlockRequest(@Valid @RequestBody CreateCardBlockRequestDto dto) {
        cardFacade.createCardBlockRequest(dto);
    }

    @Override
    @PatchMapping("/transfer")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void transfer(@Valid @RequestBody TransferAttributesDto dto) {
        cardFacade.transfer(dto);
    }

    @Override
    @GetMapping("/balance")
    public BalanceGetDto getBalanceForCurrentUser(@Valid @ModelAttribute BalanceRequestDto dto) {
        return cardFacade.getBalanceForCurrentUser(dto);
    }
}
