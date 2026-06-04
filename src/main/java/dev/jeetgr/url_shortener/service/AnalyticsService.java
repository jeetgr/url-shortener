package dev.jeetgr.url_shortener.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import dev.jeetgr.url_shortener.repository.ShortUrlRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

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
