package dev.jeetgr.url_shortener.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import dev.jeetgr.url_shortener.dto.PageResponse;
import dev.jeetgr.url_shortener.dto.shorturl.CreateShortUrlRequest;
import dev.jeetgr.url_shortener.dto.shorturl.ShortUrlResponse;
import dev.jeetgr.url_shortener.entity.ShortUrl;
import dev.jeetgr.url_shortener.entity.User;
import dev.jeetgr.url_shortener.exception.ShortCodeAlreadyExistsException;
import dev.jeetgr.url_shortener.exception.ShortUrlAccessDeniedException;
import dev.jeetgr.url_shortener.exception.ShortUrlExpiredException;
import dev.jeetgr.url_shortener.exception.ShortUrlNotFoundException;
import dev.jeetgr.url_shortener.repository.ShortUrlRepository;
import dev.jeetgr.url_shortener.repository.UserRepository;
import dev.jeetgr.url_shortener.security.CurrentUser;
import dev.jeetgr.url_shortener.util.ShortCodeGenerator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ShortUrlService {

    private final ShortUrlRepository shortUrlRepository;

    private final UserRepository userRepository;

    private final AnalyticsService analyticsService;

    @Transactional
    public ShortUrlResponse create(
            CreateShortUrlRequest request,
            CurrentUser currentUser) {

        @SuppressWarnings("null")
        User user = userRepository
                .findById(currentUser.getId())
                .orElseThrow();

        ShortUrl shortUrl = new ShortUrl();

        shortUrl.setId(UUID.randomUUID());
        shortUrl.setOriginalUrl(request.getOriginalUrl());

        String shortCode;

        if (request.getCustomAlias() != null
                && !request.getCustomAlias().isBlank()) {

            shortCode = request.getCustomAlias();

            if (shortUrlRepository
                    .findByShortCode(shortCode)
                    .isPresent()) {
                throw new ShortCodeAlreadyExistsException();
            }

        } else {

            do {
                shortCode = ShortCodeGenerator.generate();

            } while (shortUrlRepository
                    .findByShortCode(shortCode)
                    .isPresent());
        }

        shortUrl.setShortCode(shortCode);
        shortUrl.setClickCount(0L);
        shortUrl.setCreatedAt(Instant.now());
        shortUrl.setExpiresAt(request.getExpiresAt());
        shortUrl.setUser(user);

        shortUrlRepository.save(shortUrl);

        return new ShortUrlResponse(
                shortUrl.getId(),
                shortUrl.getOriginalUrl(),
                shortUrl.getShortCode(),
                shortUrl.getClickCount(),
                shortUrl.getCreatedAt());
    }

    @Cacheable(value = "shortUrls", key = "#shortCode")
    public String getCachedOriginalUrl(String shortCode) {

        ShortUrl shortUrl = shortUrlRepository
                .findByShortCode(shortCode)
                .orElseThrow(ShortUrlNotFoundException::new);

        if (shortUrl.getExpiresAt() != null && shortUrl.getExpiresAt().isBefore(Instant.now())) {
            throw new ShortUrlExpiredException();
        }

        return shortUrl.getOriginalUrl();
    }

    public String redirect(String shortCode) {

        analyticsService.incrementClickCount(shortCode);

        return getCachedOriginalUrl(shortCode);
    }

    public PageResponse<ShortUrlResponse> getUserShortUrls(CurrentUser currentUser, Pageable pageable) {

        Page<ShortUrl> page = shortUrlRepository
                .findAllByUserId(
                        currentUser.getId(),
                        pageable);

        List<ShortUrlResponse> items = page
                .getContent()
                .stream()
                .map(shortUrl -> new ShortUrlResponse(
                        shortUrl.getId(),
                        shortUrl.getOriginalUrl(),
                        shortUrl.getShortCode(),
                        shortUrl.getClickCount(),
                        shortUrl.getCreatedAt()))
                .toList();

        return new PageResponse<>(
                items,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.hasNext());
    }

    @SuppressWarnings("null")
    @Transactional
    public void delete(UUID shortUrlId, CurrentUser currentUser) {

        ShortUrl shortUrl = shortUrlRepository
                .findByIdAndUserId(shortUrlId, currentUser.getId())
                .orElseThrow(ShortUrlAccessDeniedException::new);

        shortUrlRepository.delete(shortUrl);
    }
}
