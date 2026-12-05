package com.github.zh333kv.autosales.service.impl;

import com.github.zh333kv.autosales.entity.User;
import com.github.zh333kv.autosales.exceptions.NotFoundException;
import com.github.zh333kv.autosales.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private UserServiceImpl userService;
    @Test
    void getById_shouldReturnUser() {
        User user = new User();
        user.setId(1L);
        user.setEmail("test@example.com");

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        User result = userService.getById(1L);

        assertEquals(user, result);
    }

    @Test
    void getById_shouldThrowExceptionWhenUserNotFound() {
        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> userService.getById(1L)
        );

        assertEquals("Пользователь не найден", exception.getMessage());
    }

    @Test
    void getByEmail_shouldReturnUser() {
        User user = new User();
        user.setId(1L);
        user.setEmail("test@example.com");

        when(userRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.of(user));

        User result = userService.getByEmail("test@example.com");

        assertEquals(user, result);
    }

    @Test
    void getByEmail_shouldThrowExceptionWhenUserNotFound() {
        when(userRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.empty());

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> userService.getByEmail("test@example.com")
        );

        assertEquals("Пользователь не найден", exception.getMessage());
    }
}
