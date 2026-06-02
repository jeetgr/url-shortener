package dev.jeetgr.url_shortener.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.jeetgr.url_shortener.dto.shorturl.CreateShortUrlRequest;
import dev.jeetgr.url_shortener.dto.shorturl.ShortUrlResponse;
import dev.jeetgr.url_shortener.entity.User;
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
            Authentication authentication) {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        User user = userDetails.getUser();

        return shortUrlService.create(request, user);
    }
}
