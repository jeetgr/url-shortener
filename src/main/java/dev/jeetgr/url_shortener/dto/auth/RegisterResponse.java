package dev.jeetgr.url_shortener.dto.auth;

import java.time.Instant;
import java.util.UUID;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class RegisterResponse {

    private final UUID id;
    private final String email;
    private final Instant createdAt;
}
