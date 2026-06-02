package dev.jeetgr.url_shortener.service;

import dev.jeetgr.url_shortener.entity.User;
import dev.jeetgr.url_shortener.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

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
