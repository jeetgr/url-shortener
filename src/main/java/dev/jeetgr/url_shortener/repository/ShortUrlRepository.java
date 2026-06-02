package dev.jeetgr.url_shortener.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.jeetgr.url_shortener.entity.ShortUrl;

public interface ShortUrlRepository
        extends JpaRepository<ShortUrl, UUID> {

    Optional<ShortUrl> findByShortCode(String shortCode);
}
