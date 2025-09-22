package com.example.notion_like.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.notion_like.entity.User;
import com.example.notion_like.repo.AuthRepo;

import jakarta.transaction.Transactional;


@Service
public class UserDetailsServiceIml implements UserDetailsService{

    @Autowired
    private AuthRepo authrepo;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username){
        User user = authrepo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        return user;
    }
}
