package com.example.bankcards.controller.openapi;

import com.example.bankcards.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Cards", description = "Card management API")
public interface CardOpenApi {

    @Operation(
            summary = "Get all cards",
            description = "Available only for administrators."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Cards retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = CardGetForAdminDto.class),
                            examples = @ExampleObject(value = """
                                    [
                                       {
                                         "id": 1,
                                         "number": "**** **** **** 1234",
                                         "owner": "Ivanov Ivan Ivanovich",
                                         "status": "ACTIVATED",
                                         "validityPeriod": "2029-06-25"
                                       },
                                       {
                                          "id": 2,
                                          "number": "**** **** **** 1111",
                                          "owner": "Petrov Petr Petrovich",
                                          "status": "ACTIVATED",
                                          "validityPeriod": "2030-05-25"
                                        }
                                     ]
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Access denied",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                        "message": "Access Denied"
                                    }
                                    """)
                    )
            )
    })
    List<CardGetForAdminDto> findAll();

    @Operation(
            summary = "Create card",
            description = "Available only for administrators."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200",
                    description = "Card created successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = CardGetForAdminDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                         "id": 1,
                                         "number": "**** **** **** 1234",
                                         "owner": "Ivanov Ivan Ivanovich",
                                         "status": "BLOCKED",
                                         "validityPeriod": "2029-06-25"
                                     }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                        "message": "validityPeriod: Card must have future expiration date"
                                    }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "user not found"
                                    }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validate period less the 1 year",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "Validate period of card can't be less then 1 year"
                                    }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "This card number already exists",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                        "message": "Key (number)=(7131716697141234) already exists."
                                    }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Access denied",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                        "message": "Access Denied"
                                    }
                                    """)
                    )
            )
    })
    CardGetForAdminDto create(@Valid @RequestBody CreateCardDto dto);

    @Operation(
            summary = "Block card",
            description = "Available only for administrators."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Card blocked successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = CardGetForAdminDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "id": 1,
                                       "number": "**** **** **** 1234",
                                       "owner": "Ivanov Ivan Ivanovich",
                                       "status": "BLOCKED",
                                       "validityPeriod": "2029-06-25"
                                     }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "cardNumber: Card number must not be empty"
                                    }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Card not found",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "Card not found"
                                     }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Access denied",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                        "message": "Access Denied"
                                    }
                                    """)
                    )
            )
    })
    CardGetForAdminDto block(@Valid @RequestBody ChangeCardStatusDto dto);

    @Operation(
            summary = "Activate card",
            description = "Available only for administrators."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Card activated successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = CardGetForAdminDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "id": 1,
                                       "number": "**** **** **** 1234",
                                       "owner": "Ivanov Ivan Ivanovich",
                                       "status": "ACTIVATED",
                                       "validityPeriod": "2029-06-25"
                                     }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "cardNumber: Card number must be 16 digits"
                                    }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Card not found",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "Card not found"
                                     }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Access denied",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                        "message": "Access Denied"
                                    }
                                    """)
                    )
            )
    })
    CardGetForAdminDto active(@Valid @RequestBody ChangeCardStatusDto dto);

    @Operation(
            summary = "Delete card",
            description = "Available only for administrators."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Card deleted successfully"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "cardNumber: Card number must be 16 digits"
                                    }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Access denied",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                        "message": "Access Denied"
                                    }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Card not empty",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "Card not empty"
                                    }
                                    """)
                    )
            )
    })
    void delete(@Valid @RequestBody DeleteCardDto dto);

    @Operation(
            summary = "Get current user cards",
            description = "Users can search for a single card using the 4 decimal places at the end of the card number, or access all of their cards."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Cards retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = CardGetForUserDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "content": [
                                         {
                                           "balance": 0,
                                           "id": 3,
                                           "number": "**** **** **** 1111",
                                           "owner": "Ivanov Ivan Ivanovich",
                                           "status": "BLOCKED",
                                           "validityPeriod": "2030-05-25"
                                         },
                                         {
                                           "balance": 0,
                                           "id": 1,
                                           "number": "**** **** **** 1234",
                                           "owner": "Ivanov Ivan Ivanovich",
                                           "status": "ACTIVATED",
                                           "validityPeriod": "2029-06-25"
                                         }
                                       ],
                                       "empty": false,
                                       "first": true,
                                       "last": true,
                                       "number": 0,
                                       "numberOfElements": 2,
                                       "pageable": {
                                         "offset": 0,
                                         "pageNumber": 0,
                                         "pageSize": 20,
                                         "paged": true,
                                         "sort": {
                                           "empty": true,
                                           "sorted": false,
                                           "unsorted": true
                                         },
                                         "unpaged": false
                                       },
                                       "size": 20,
                                       "sort": {
                                         "empty": true,
                                         "sorted": false,
                                         "unsorted": true
                                       },
                                       "totalElements": 2,
                                       "totalPages": 1
                                     }
                                    """)
                    )
            )
    })
    Page<CardGetForUserDto> findByCurrentUser(@RequestParam(required = false) String search, Pageable pageable);

    @Operation(summary = "Create card block request")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Block request created"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Card not found",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "Card not found"
                                     }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "cardNumber: Card number must be 16 digits"
                                    }
                                    """)
                    )
            )
    })
    void createBlockRequest(@Valid @RequestBody CreateCardBlockRequestDto dto);

    @Operation(summary = "Transfer money between cards of current user")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Transfer completed"),
            @ApiResponse(
                    responseCode = "409",
                    description = "Not enough money",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "Not enough money"
                                    }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "transferAmount: Transfer amount must be positive"
                                    }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Card not found",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "Card not found"
                                     }
                                    """)
                    )
            )
    })
    void transfer(@Valid @RequestBody TransferAttributesDto dto);

    @Operation(summary = "Get current user card balance")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Balance retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BalanceGetDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "balance": 14.67
                                     }
                                    """)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Card not found",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponseDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                       "message": "Card not found"
                                     }
                                    """)
                    )
            )
    })
    BalanceGetDto getBalanceForCurrentUser(@Valid @ModelAttribute BalanceRequestDto dto);
}
