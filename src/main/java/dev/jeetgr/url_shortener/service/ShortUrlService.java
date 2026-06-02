package dev.jeetgr.url_shortener.service;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;

import dev.jeetgr.url_shortener.dto.shorturl.CreateShortUrlRequest;
import dev.jeetgr.url_shortener.dto.shorturl.ShortUrlResponse;
import dev.jeetgr.url_shortener.entity.ShortUrl;
import dev.jeetgr.url_shortener.entity.User;
import dev.jeetgr.url_shortener.repository.ShortUrlRepository;
import dev.jeetgr.url_shortener.util.ShortCodeGenerator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ShortUrlService {

    private final ShortUrlRepository shortUrlRepository;

    @Transactional
    public ShortUrlResponse create(
            CreateShortUrlRequest request,
            User user) {

        ShortUrl shortUrl = new ShortUrl();

        shortUrl.setId(UUID.randomUUID());
        shortUrl.setOriginalUrl(request.getOriginalUrl());
        shortUrl.setShortCode(ShortCodeGenerator.generate());
        shortUrl.setClickCount(0L);
        shortUrl.setCreatedAt(Instant.now());
        shortUrl.setUser(user);

        shortUrlRepository.save(shortUrl);

        return new ShortUrlResponse(
                shortUrl.getId(),
                shortUrl.getOriginalUrl(),
                shortUrl.getShortCode(),
                shortUrl.getClickCount(),
                shortUrl.getCreatedAt());
    }
}
