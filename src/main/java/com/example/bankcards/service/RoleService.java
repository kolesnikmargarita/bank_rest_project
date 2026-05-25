package com.example.bankcards.service;

import com.example.bankcards.entity.Role;
import com.example.bankcards.entity.RoleEnum;
import com.example.bankcards.repository.RoleRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

    public Role findByName(RoleEnum roleEnum) {
        Optional<Role> optionalRole = roleRepository.findByName(roleEnum);

        if(optionalRole.isEmpty()) {
            throw new EntityNotFoundException("role not found");
        }

        return optionalRole.get();
    }
}
