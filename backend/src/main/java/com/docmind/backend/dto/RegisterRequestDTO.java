package com.docmind.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequestDTO {
    @NotBlank(message = "用户名不能为空")
    @Size(min=3,max=50,message = "用户名长度必须为 3-50位")
    private String username;

    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    @Size(max=100,message = "邮箱长度不能超过一百位")
    private String email;

    @NotBlank(message = "密码不能为空")
    @Size(min=6,max=64,message = "密码长度必须为6-64位")
    private String password;

}
