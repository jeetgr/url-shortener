package dev.jeetgr.url_shortener.dto.auth;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class RegisterResponse {

    private final UUID id;
    private final String email;
    private final Instant createdAt;
}
