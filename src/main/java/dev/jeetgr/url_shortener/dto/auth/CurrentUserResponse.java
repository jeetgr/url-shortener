package dev.jeetgr.url_shortener.dto.auth;

import java.util.UUID;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class CurrentUserResponse {

    private final UUID id;

    private final String email;
}
