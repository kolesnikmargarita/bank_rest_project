package com.example.bankcards.controller;

import com.example.bankcards.dto.SetRoleDto;
import com.example.bankcards.dto.UserGetDto;
import com.example.bankcards.entity.RoleEnum;
import com.example.bankcards.facade.UserFacade;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class UserControllerTest {

    private MockMvc mockMvc;

    private UserFacade userFacade;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {

        userFacade = Mockito.mock(UserFacade.class);

        UserController controller = new UserController(userFacade);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();
    }

    @Test
    void changeRole_shouldReturnUpdatedUser() throws Exception {

        SetRoleDto request = new SetRoleDto();
        request.setUsername("user");
        request.setRoleName(RoleEnum.ROLE_ADMIN);

        UserGetDto response = new UserGetDto();

        when(userFacade.setRole(any(SetRoleDto.class)))
                .thenReturn(response);

        mockMvc.perform(patch("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk()
                );
    }

    @Test
    void changeRole_shouldReturnBadRequest_whenUsernameIsBlank() throws Exception {

        SetRoleDto request = new SetRoleDto();
        request.setUsername("");
        request.setRoleName(RoleEnum.ROLE_ADMIN);

        mockMvc.perform(patch("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void changeRole_shouldReturnBadRequest_whenRoleIsNull() throws Exception {

        SetRoleDto request = new SetRoleDto();
        request.setUsername("user");

        mockMvc.perform(patch("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}