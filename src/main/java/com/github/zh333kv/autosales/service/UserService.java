package com.github.zh333kv.autosales.service;

import com.github.zh333kv.autosales.entity.User;

import java.util.Optional;

public interface UserService {
    User getByEmail(String email);
    User getById(Long id);
    Optional<User> findByEmail(String email);
}
