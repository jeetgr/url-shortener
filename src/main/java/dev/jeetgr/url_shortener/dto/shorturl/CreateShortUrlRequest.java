package dev.jeetgr.url_shortener.dto.shorturl;

import java.time.Instant;

import jakarta.validation.constraints.Pattern;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateShortUrlRequest {

    @Pattern(regexp = "^(https?://).+", message = "URL must start with http:// or https://")
    private String originalUrl;

    private String customAlias;

    private Instant expiresAt;
}
