package dev.jeetgr.url_shortener.exception;

public class ShortCodeAlreadyExistsException
        extends RuntimeException {

    public ShortCodeAlreadyExistsException() {
        super("Short code already exists");
    }
}
