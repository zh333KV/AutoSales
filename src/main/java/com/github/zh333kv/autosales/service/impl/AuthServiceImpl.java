package com.github.zh333kv.autosales.service.impl;

import com.github.zh333kv.autosales.dto.RegisterRequest;
import com.github.zh333kv.autosales.entity.Role;
import com.github.zh333kv.autosales.entity.User;
import com.github.zh333kv.autosales.repository.UserRepository;
import com.github.zh333kv.autosales.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Пользователь с таким email уже существует");
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setPhone(request.getPhone());
        user.setCity(request.getCity());
        user.setRole(Role.USER);
        user.setEnabled(true);
        return userRepository.save(user);
    }
}
