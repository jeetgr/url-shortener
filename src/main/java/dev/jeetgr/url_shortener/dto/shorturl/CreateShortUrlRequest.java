package dev.jeetgr.url_shortener.dto.shorturl;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateShortUrlRequest {

    @NotBlank
    private String originalUrl;
}
