package com.docmind.backend.controller;

import com.docmind.backend.common.ApiResponse;
import com.docmind.backend.dto.LoginRequestDTO;
import com.docmind.backend.dto.LoginResponse;
import com.docmind.backend.dto.RegisterRequestDTO;
import com.docmind.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService){
        this.authService=authService;
    }
    @PostMapping("/register")
    public ApiResponse<Void> register(
            @Valid @RequestBody RegisterRequestDTO request){
        authService.register(request);
        return ApiResponse.success("注册成功",null);
    }

    @PostMapping ("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequestDTO request){
        String token=authService.login(request);
        LoginResponse response=new LoginResponse(token);
        return ApiResponse.success("登录成功",response);
    }


}
