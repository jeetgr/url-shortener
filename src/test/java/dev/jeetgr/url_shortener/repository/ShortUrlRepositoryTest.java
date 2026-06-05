package dev.jeetgr.url_shortener.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import org.junit.jupiter.api.Test;

import dev.jeetgr.url_shortener.AbstractPostgresTest;
import dev.jeetgr.url_shortener.entity.ShortUrl;
import dev.jeetgr.url_shortener.entity.User;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ShortUrlRepositoryTest extends AbstractPostgresTest {

    @Autowired
    private ShortUrlRepository shortUrlRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldFindByShortCode() {
        var user = new User();

        user.setId(UUID.randomUUID());
        user.setEmail(UUID.randomUUID() + "@example.com");
        user.setPasswordHash("password");
        user.setCreatedAt(Instant.now());

        userRepository.saveAndFlush(user);

        String shortCode = UUID.randomUUID().toString().substring(0, 8);

        var shortUrl = new ShortUrl();

        shortUrl.setId(UUID.randomUUID());
        shortUrl.setOriginalUrl("https://google.com");
        shortUrl.setShortCode(shortCode);
        shortUrl.setClickCount(0L);
        shortUrl.setCreatedAt(Instant.now());
        shortUrl.setUser(user);
        shortUrlRepository.saveAndFlush(shortUrl);

        var result = shortUrlRepository.findByShortCode(shortCode);

        assertThat(result).isPresent();

        assertThat(result.get().getOriginalUrl()).isEqualTo("https://google.com");
    }
}
