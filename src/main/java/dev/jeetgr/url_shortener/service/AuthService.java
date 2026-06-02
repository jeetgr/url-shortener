package dev.jeetgr.url_shortener.service;

import dev.jeetgr.url_shortener.dto.auth.RegisterRequest;
import dev.jeetgr.url_shortener.dto.auth.RegisterResponse;
import dev.jeetgr.url_shortener.entity.User;
import dev.jeetgr.url_shortener.exception.EmailAlreadyExistsException;
import dev.jeetgr.url_shortener.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException();
        }

        User user = new User();

        user.setId(UUID.randomUUID());
        user.setEmail(request.getEmail());
        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );
        user.setCreatedAt(Instant.now());

        userRepository.save(user);

        return new RegisterResponse(
                user.getId(),
                user.getEmail(),
                user.getCreatedAt()
        );
    }
}
