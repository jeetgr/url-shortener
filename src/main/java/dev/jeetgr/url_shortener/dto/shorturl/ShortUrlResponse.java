package dev.jeetgr.url_shortener.dto.shorturl;

import java.time.Instant;
import java.util.UUID;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ShortUrlResponse {

    private final UUID id;

    private final String originalUrl;

    private final String shortCode;

    private final Long clickCount;

    private final Instant createdAt;
}
