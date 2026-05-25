package com.example.bankcards.controller;


import com.example.bankcards.controller.openapi.AuthOpenApi;
import com.example.bankcards.dto.LoginRequestDto;
import com.example.bankcards.dto.RegisterRequestDto;
import com.example.bankcards.dto.TokenResponseDto;
import com.example.bankcards.facade.AuthFacade;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SecurityScheme(type = SecuritySchemeType.HTTP, name = "bearerAuth", scheme = "bearer", bearerFormat = "JWT")
//@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController implements AuthOpenApi {

    private final AuthFacade authFacade;

    @Override
    @PostMapping("/login")
    public TokenResponseDto login(@Valid @RequestBody LoginRequestDto dto) {
        return authFacade.login(dto);
    }

    @Override
    @PostMapping("/registration")
    public TokenResponseDto register(@Valid @RequestBody RegisterRequestDto dto) {
        return authFacade.register(dto);
    }
}
