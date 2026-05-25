package com.example.bankcards.facade;


import com.example.bankcards.dto.LoginRequestDto;
import com.example.bankcards.dto.RegisterRequestDto;
import com.example.bankcards.dto.TokenResponseDto;
import com.example.bankcards.entity.RoleEnum;
import com.example.bankcards.service.RoleService;
import com.example.bankcards.service.UserService;
import com.example.bankcards.service.AuthService;
import com.example.bankcards.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class AuthFacade {

    private final JwtService jwtService;
    private final AuthService authService;
    private final UserService userService;
    private final RoleService roleService;

    @Transactional(readOnly = true)
    public TokenResponseDto login(LoginRequestDto dto) {
        final String username = dto.getUsername();
        final String password = dto.getPassword();

        authService.login(username, password);

        return jwtService.generateToken(username);
    }

    @Transactional
    public TokenResponseDto register(RegisterRequestDto dto) {
        final String username = dto.getUsername();
        final String password = dto.getPassword();
        final String name = dto.getName();

        userService.createUser(username, password, name, roleService.findByName(RoleEnum.ROLE_USER));

        authService.login(username, password);

        return jwtService.generateToken(username);
    }
}
