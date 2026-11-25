package com.docmind.backend.service;

import com.docmind.backend.dto.RegisterRequestDTO;

public interface AuthService {
    void register(RegisterRequestDTO request);
}
