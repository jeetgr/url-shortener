package dev.jeetgr.url_shortener.exception;

public class ShortUrlExpiredException extends RuntimeException {

    public ShortUrlExpiredException() {
        super("Short URL has expired");
    }
}
