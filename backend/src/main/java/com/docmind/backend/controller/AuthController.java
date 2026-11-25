package com.docmind.backend.controller;

import com.docmind.backend.common.ApiResponse;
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

}
