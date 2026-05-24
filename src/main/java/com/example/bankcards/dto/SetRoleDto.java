package com.example.bankcards.dto;

import com.example.bankcards.entity.RoleEnum;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SetRoleDto {

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Role is required")
    private RoleEnum roleName;
}
