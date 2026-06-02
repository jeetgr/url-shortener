package dev.jeetgr.url_shortener.exception;

public class ShortUrlNotFoundException extends RuntimeException {

    public ShortUrlNotFoundException() {
        super("Short URL not found");
    }
}
