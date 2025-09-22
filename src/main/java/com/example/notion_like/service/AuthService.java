package com.example.notion_like.service;

import java.time.LocalDateTime;
import java.util.Set;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.notion_like.dto.LoginRequest;
import com.example.notion_like.dto.LoginResponse;
import com.example.notion_like.dto.RegisterRequest;
import com.example.notion_like.entity.Role;
import com.example.notion_like.entity.User;
import com.example.notion_like.repo.AuthRepo;
import com.example.notion_like.repo.RoleRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final JwtService jwtService;
    private final AuthRepo authRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final RoleRepo roleRepo;

    @Transactional
    public void register(RegisterRequest request){
        if(authRepo.existsByEmail(request.getEmail())){
            throw new IllegalStateException("Email already taken");
        }
        if(authRepo.existsByUsername(request.getUsername())){
            throw new IllegalStateException("Username already taken");
        }   

        User user = User.builder().username(request.getUsername())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .nickname(request.getNickname())
            .build();
        
        Role userRole = roleRepo.findByName("ROLE_USER");
        if (userRole == null) {
            throw new RuntimeException("Default user role not found. Please ensure roles are properly initialized.");
        }
        user.setRoles(Set.of(userRole));
        
        user.setEnabled(true);
        user.setCreatedAt(LocalDateTime.now());
        
        authRepo.save(user);
    }

    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
            new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                request.getUsername(), request.getPassword()
            )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        User user = authRepo.findByUsername(authentication.getName()).orElseThrow(() -> new RuntimeException("User not found"));

        String jwt = jwtService.generateToken(user);

        user.setLastLoginTime(LocalDateTime.now());
        authRepo.save(user);

        return LoginResponse.builder().token(jwt).username(user.getUsername()).nickname(user.getNickname()).roles(user.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList()).build();
    }

    
}
