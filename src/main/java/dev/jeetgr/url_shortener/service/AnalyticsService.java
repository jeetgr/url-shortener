package dev.jeetgr.url_shortener.service;

import jakarta.transaction.Transactional;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import dev.jeetgr.url_shortener.repository.ShortUrlRepository;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final ShortUrlRepository shortUrlRepository;

    @Async
    @Transactional
    public void incrementClickCount(String shortCode) {
        shortUrlRepository.incrementClickCount(shortCode);
    }
}
