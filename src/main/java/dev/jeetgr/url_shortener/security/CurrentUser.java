package dev.jeetgr.url_shortener.security;

import java.util.UUID;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class CurrentUser {

    private final UUID id;

    private final String email;
}
