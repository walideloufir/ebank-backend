package com.ebank.core;

import com.ebank.core.entity.Role;
import com.ebank.core.entity.User;
import com.ebank.core.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final UserRepository userRepo;
    private final BCryptPasswordEncoder encoder;

    @Bean
    CommandLineRunner seedUsers() {
        return args -> {
            if (!userRepo.existsByLogin("agent")) {
                userRepo.save(User.builder()
                        .login("agent")
                        .password(encoder.encode("agent123"))
                        .role(Role.AGENT_GUICHET)
                        .build());
            }

            if (!userRepo.existsByLogin("client")) {
                userRepo.save(User.builder()
                        .login("client")
                        .password(encoder.encode("client123"))
                        .role(Role.CLIENT)
                        .build());
            }
        };
    }
}
