package com.example.bankcards.dto;

import lombok.Data;

@Data
public class RegisterRequestDto {
    private String name;
    private String username;
    private String password;
}
