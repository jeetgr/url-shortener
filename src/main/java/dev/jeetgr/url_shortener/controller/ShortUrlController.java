package dev.jeetgr.url_shortener.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.jeetgr.url_shortener.dto.shorturl.CreateShortUrlRequest;
import dev.jeetgr.url_shortener.dto.shorturl.ShortUrlResponse;
import dev.jeetgr.url_shortener.security.CustomUserDetails;
import dev.jeetgr.url_shortener.service.ShortUrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/urls")
@RequiredArgsConstructor
public class ShortUrlController {

    private final ShortUrlService shortUrlService;

    @PostMapping
    public ShortUrlResponse create(
            @Valid @RequestBody CreateShortUrlRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        return shortUrlService.create(request, userDetails.getCurrentUser());
    }

    @GetMapping
    public List<ShortUrlResponse> getUserShortUrls(
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        return shortUrlService.getUserShortUrls(userDetails.getCurrentUser());
    }

    @DeleteMapping("/{shortUrlId}")
    public void deleteShortUrl(
            @PathVariable UUID shortUrlId,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        shortUrlService.delete(shortUrlId, userDetails.getCurrentUser());
    }
}
