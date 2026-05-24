package com.example.bankcards.controller;

import com.example.bankcards.dto.SetRoleDto;
import com.example.bankcards.dto.UserGetDto;
import com.example.bankcards.facade.UserFacade;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserFacade userFacade;

    @PatchMapping
    public UserGetDto changeRole(@Valid @RequestBody SetRoleDto dto) {
        return userFacade.setRole(dto);
    }
}
