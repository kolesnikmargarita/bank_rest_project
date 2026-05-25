package com.example.bankcards.controller.openapi;

import com.example.bankcards.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Cards", description = "Card management API")
public interface CardOpenApi {

    @Operation(summary = "Get all cards")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cards retrieved successfully"),
            @ApiResponse(
                    responseCode = "403",
                    description = "Access denied",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    List<CardGetForAdminDto> findAll();

    @Operation(summary = "Create card")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Card created successfully"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    CardGetForAdminDto create(@Valid @RequestBody CreateCardDto dto);

    @Operation(summary = "Block card")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Card blocked successfully"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Card not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    CardGetForAdminDto block(@Valid @RequestBody ChangeCardStatusDto dto);

    @Operation(summary = "Activate card")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Card activated successfully"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Card not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    CardGetForAdminDto active(@Valid @RequestBody ChangeCardStatusDto dto);

    @Operation(summary = "Delete card")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Card deleted successfully"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Card not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    void delete(@Valid @RequestBody DeleteCardDto dto);

    @Operation(summary = "Get current user cards")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cards retrieved successfully")
    })
    Page<CardGetForUserDto> findByCurrentUser(@RequestParam(required = false) String search, Pageable pageable);

    @Operation(summary = "Create card block request")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Block request created"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Card not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    void createBlockRequest(@Valid @RequestBody CreateCardBlockRequestDto dto);

    @Operation(summary = "Transfer money between cards")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Transfer completed"),
            @ApiResponse(
                    responseCode = "409",
                    description = "Not enough money",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Transfer validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    void transfer(@Valid @RequestBody TransferAttributesDto dto);

    @Operation(summary = "Get current user card balance")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Balance retrieved successfully"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Card not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    BalanceGetDto getBalanceForCurrentUser(@Valid @ModelAttribute BalanceRequestDto dto);
}
