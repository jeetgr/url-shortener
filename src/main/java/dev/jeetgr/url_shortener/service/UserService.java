package dev.jeetgr.url_shortener.service;

import java.time.Instant;
import java.util.UUID;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import dev.jeetgr.url_shortener.entity.User;
import dev.jeetgr.url_shortener.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public User createUser() {
        User user = new User();

        user.setId(UUID.randomUUID());
        user.setEmail("test@example.com");
        user.setPasswordHash("hashed_password");
        user.setCreatedAt(Instant.now());

        userRepository.save(user);

        user.setEmail("updated@example.com");

        return user;
    }
}
