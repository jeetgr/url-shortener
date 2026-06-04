package dev.jeetgr.url_shortener.exception;

public class ShortUrlAccessDeniedException extends RuntimeException {

    public ShortUrlAccessDeniedException() {
        super("Access denied");
    }
}
