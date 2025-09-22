package com.example.notion_like.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.notion_like.entity.Role;
import com.example.notion_like.repo.RoleRepo;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepo roleRepo;

    @Override
    public void run(String... args) throws Exception {
        // 初始化角色数据
        initializeRoles();
    }

    private void initializeRoles() {
        if (roleRepo.count() == 0) {
            // 创建默认角色
            Role userRole = new Role();
            userRole.setName("ROLE_USER");
            roleRepo.save(userRole);

            Role moderatorRole = new Role();
            moderatorRole.setName("ROLE_MODERATOR");
            roleRepo.save(moderatorRole);

            Role adminRole = new Role();
            adminRole.setName("ROLE_ADMIN");
            roleRepo.save(adminRole);

            System.out.println("Default roles initialized successfully!");
        }
    }
}