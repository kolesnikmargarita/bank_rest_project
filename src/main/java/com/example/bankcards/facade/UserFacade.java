package com.example.bankcards.facade;

import com.example.bankcards.dto.SetRoleDto;
import com.example.bankcards.dto.UserGetDto;
import com.example.bankcards.entity.User;
import com.example.bankcards.mapper.UserMapper;
import com.example.bankcards.service.RoleService;
import com.example.bankcards.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserFacade {

    private final UserService userService;
    private final RoleService roleService;

    public UserGetDto setRole(SetRoleDto dto) {
        User user = userService.setRole(dto.getUsername(), roleService.findByName(dto.getRoleName().name()));
        return UserMapper.toGetDto(user);
    }
}
