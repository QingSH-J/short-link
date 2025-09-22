package com.example.notion_like.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * 登录响应 DTO
 * 封装用户成功登录后，服务器返回给客户端的信息。
 */
@Data
@Builder 
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

    /**
     * JSON Web Token (JWT)
     * 前端将保存此 Token，并在后续请求的 Header 中携带它，用于身份验证。
     */
    private String token;

    /**
     * Token 类型，通常是 "Bearer"。
     * 这是 OAuth 2.0 规范的一部分。
     */
    @Builder.Default // Lombok Builder 默认值
    private String tokenType = "Bearer";

    /**
     * 登录的用户名
     * 用于在前端显示 "Welcome, [username]!" 等信息。
     */
    private String username;

    /**
     * 用户的昵称
     * 同样用于前端UI展示。
     */
    private String nickname;


    /**
     * 用户的角色列表
     * 前端可以根据角色列表来动态显示或隐藏某些UI元素（如“管理后台”按钮）。
     */
    private List<String> roles;
}