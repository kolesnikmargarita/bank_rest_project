package com.example.bankcards.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    private AuthenticationProvider authenticationProvider;
    private AuthService authService;

    @BeforeEach
    void setUp() {
        authenticationProvider = mock(AuthenticationProvider.class);
        authService = new AuthService(authenticationProvider);
        SecurityContextHolder.clearContext();
    }

    @Test
    void login_successful_setsAuthenticationInContext() {
        String username = "alice";
        String password = "password";

        Authentication authMock = mock(Authentication.class);
        when(authenticationProvider.authenticate(any())).thenReturn(authMock);

        authService.login(username, password);

        // Проверяем, что authenticationProvider вызван с правильными аргументами
        ArgumentCaptor<UsernamePasswordAuthenticationToken> captor = ArgumentCaptor.forClass(UsernamePasswordAuthenticationToken.class);
        verify(authenticationProvider).authenticate(captor.capture());

        UsernamePasswordAuthenticationToken token = captor.getValue();
        assertEquals(username, token.getName());
        assertEquals(password, token.getCredentials());

        // Проверяем, что SecurityContextHolder содержит правильную аутентификацию
        assertSame(authMock, SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void login_failed_throwsException() {
        String username = "alice";
        String password = "wrong";

        when(authenticationProvider.authenticate(any()))
                .thenThrow(new RuntimeException("Invalid credentials"));

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> authService.login(username, password));

        assertEquals("Invalid credentials", exception.getMessage());
        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }
}