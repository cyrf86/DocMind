package com.docmind.backend.service;

import com.docmind.backend.dto.LoginRequestDTO;
import com.docmind.backend.dto.RegisterRequestDTO;

public interface AuthService {
    //用户注册
    void register(RegisterRequestDTO request);

    //用户登录
    String login(LoginRequestDTO request);
}
