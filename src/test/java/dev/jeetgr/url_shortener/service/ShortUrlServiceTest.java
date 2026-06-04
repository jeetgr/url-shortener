package dev.jeetgr.url_shortener.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import dev.jeetgr.url_shortener.dto.shorturl.CreateShortUrlRequest;
import dev.jeetgr.url_shortener.entity.User;
import dev.jeetgr.url_shortener.repository.ShortUrlRepository;
import dev.jeetgr.url_shortener.repository.UserRepository;
import dev.jeetgr.url_shortener.security.CurrentUser;

public class ShortUrlServiceTest {

    @Mock
    private ShortUrlRepository shortUrlRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private AnalyticsService analyticsService;

    @InjectMocks
    private ShortUrlService shortUrlService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @SuppressWarnings("null")
    @Test
    void shouldCreateShortUrl() {

        UUID userId = UUID.randomUUID();

        CurrentUser currentUser = new CurrentUser(userId, "test@example.com");

        User user = new User();

        user.setId(userId);

        CreateShortUrlRequest request = new CreateShortUrlRequest();

        request.setOriginalUrl("https://google.com");

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        var response = shortUrlService.create(request, currentUser);

        assertThat(response).isNotNull();

        assertThat(response.getOriginalUrl()).isEqualTo("https://google.com");

        verify(shortUrlRepository, times(1)).save(any());
    }

}
