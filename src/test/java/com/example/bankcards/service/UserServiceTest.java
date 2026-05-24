package com.example.bankcards.service;

import com.example.bankcards.entity.Role;
import com.example.bankcards.entity.RoleEnum;
import com.example.bankcards.entity.User;
import com.example.bankcards.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createUser_shouldEncodePasswordAndSaveUser() {
        String username = "john";
        String password = "password";
        String name = "John Doe";

        User user = new User();
        user.setUsername(username);
        user.setName(name);

        when(passwordEncoder.encode(password)).thenReturn("hashedPassword");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User created = userService.createUser(username, password, name);

        assertEquals(username, created.getUsername());
        assertEquals(name, created.getName());
        assertEquals("hashedPassword", created.getPassword());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void getCurrentUser_shouldReturnUser_whenExists() {
        String username = "john";
        User user = new User();
        user.setUsername(username);

        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn(username);

        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);

        when(userRepository.findByUsername(username)).thenReturn(Optional.of(user));

        User currentUser = userService.getCurrentUser();

        assertEquals(user, currentUser);
    }

    @Test
    void getCurrentUser_shouldThrowException_whenUserNotFound() {
        String username = "john";

        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn(username);

        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);

        when(userRepository.findByUsername(username)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> userService.getCurrentUser());
    }

    @Test
    void setRole_shouldUpdateRoleAndSaveUser() {
        String username = "john";
        Role role = new Role();
        role.setName(RoleEnum.ADMIN);

        User user = new User();
        user.setUsername(username);

        when(userRepository.findByUsername(username)).thenReturn(Optional.of(user));
        when(userRepository.save(user)).thenReturn(user);

        User result = userService.setRole(username, role);

        assertEquals(role, result.getRole());
        verify(userRepository).save(user);
    }

    @Test
    void setRole_shouldThrowException_whenUserNotFound() {
        String username = "john";
        Role role = new Role();

        when(userRepository.findByUsername(username)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> userService.setRole(username, role));
    }

    @Test
    void findByUsername_shouldReturnUser_whenExists() {
        String username = "john";
        User user = new User();
        user.setUsername(username);

        when(userRepository.findByUsername(username)).thenReturn(Optional.of(user));

        User result = userService.findByUsername(username);

        assertEquals(user, result);
    }

    @Test
    void findByUsername_shouldThrowException_whenUserNotFound() {
        String username = "john";

        when(userRepository.findByUsername(username)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> userService.findByUsername(username));
    }
}