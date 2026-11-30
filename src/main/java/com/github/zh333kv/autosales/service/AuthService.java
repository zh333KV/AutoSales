package com.github.zh333kv.autosales.service;

import com.github.zh333kv.autosales.dto.RegisterRequest;
import com.github.zh333kv.autosales.entity.User;

public interface AuthService {
    User register(RegisterRequest request);
}
