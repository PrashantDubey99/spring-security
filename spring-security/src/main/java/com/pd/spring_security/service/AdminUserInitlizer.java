package com.pd.spring_security.service;

import com.pd.spring_security.entity.Users;
import com.pd.spring_security.repository.UsersDetailsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminUserInitlizer {

    @Bean
    public CommandLineRunner createAdminUser(UsersDetailsRepository usersDetailsRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (usersDetailsRepository.findByUsername("admin").isEmpty()) {
                usersDetailsRepository.save(new Users("admin", passwordEncoder.encode("admin1234"), "ROLE_ADMIN"));
                System.out.println("Admin user created");
            }
        };
    }
}
