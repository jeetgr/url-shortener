package dev.jeetgr.url_shortener.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import dev.jeetgr.url_shortener.entity.ShortUrl;

public interface ShortUrlRepository
        extends JpaRepository<ShortUrl, UUID> {

    Optional<ShortUrl> findByShortCode(String shortCode);

    Page<ShortUrl> findAllByUserId(UUID userId, Pageable pageable);

    Optional<ShortUrl> findByIdAndUserId(UUID id, UUID userId);
}
