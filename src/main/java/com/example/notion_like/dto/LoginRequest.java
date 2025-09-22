package com.example.notion_like.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 登录请求 DTO
 * 封装客户端（前端）发来的登录凭证。
 */
@Data 
public class LoginRequest {

    /**
     * 用户名
     * @NotBlank 注解确保该字段不为空或仅包含空格。
     */
    @NotBlank(message = "Username cannot be blank")
    private String username;

    /**
     * 密码
     * @NotBlank 注解确保密码不为空。
     */
    @NotBlank(message = "Password cannot be blank")
    private String password;

    @NotBlank(message = "Email cannot be blank")
    private String email;
}