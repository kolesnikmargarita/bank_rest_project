package com.example.bankcards.dto;

import com.example.bankcards.entity.RoleEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SetRoleDto {

    @NotBlank(message = "Username is required")
    private String username;

    @NotNull(message = "Role is required")
    private RoleEnum roleName;
}
