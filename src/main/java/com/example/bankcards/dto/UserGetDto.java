package com.example.bankcards.dto;

import com.example.bankcards.entity.Role;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class UserGetDto {

    private Long id;
    private String name;
    private String username;
    private String roleName;
}
