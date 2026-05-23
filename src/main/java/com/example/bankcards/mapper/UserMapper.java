package com.example.bankcards.mapper;

import com.example.bankcards.dto.UserGetDto;
import com.example.bankcards.entity.User;

public class UserMapper {

    public static UserGetDto toGetDto(User entity) {
        UserGetDto dto = new UserGetDto();

        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setUsername(entity.getUsername());
        dto.setRoleName(entity.getRole().getName());

        return dto;
    }
}
