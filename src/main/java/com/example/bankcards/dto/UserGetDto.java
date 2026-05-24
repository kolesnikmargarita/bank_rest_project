package com.example.bankcards.dto;

import com.example.bankcards.entity.RoleEnum;
import lombok.Data;

@Data
public class UserGetDto {

    private Long id;
    private String name;
    private String username;
    private RoleEnum roleName;
}
