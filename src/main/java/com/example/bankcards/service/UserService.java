package com.example.bankcards.service;

import com.example.bankcards.entity.Role;
import com.example.bankcards.entity.RoleEnum;
import com.example.bankcards.entity.User;
import com.example.bankcards.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService{

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public User createUser(String username, String password, String name, Role role) {
        final User user = new User();
        user.setName(name);
        user.setUsername(username);
        final String passwordHash = passwordEncoder.encode(password);
        user.setPassword(passwordHash);
        user.setRole(role);
        return userRepository.save(user);
    }

    public User getCurrentUser() {
        final String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> optionalUser = userRepository.findByUsername(username);

        if(optionalUser.isEmpty()) {
            throw new EntityNotFoundException("current user not found");
        }

        return optionalUser.get();
    }

    public User setRole(String username, Role role) {
        User user = findByUsername(username);

        user.setRole(role);

        return userRepository.save(user);
    }

    public User findByUsername(String username) {
        Optional<User> optionalUser = userRepository.findByUsername(username);

        if(optionalUser.isEmpty()) {
            throw new EntityNotFoundException("user not found");
        }

        return optionalUser.get();
    }
}
