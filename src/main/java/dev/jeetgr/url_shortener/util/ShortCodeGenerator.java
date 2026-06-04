package dev.jeetgr.url_shortener.util;

import java.security.SecureRandom;

public class ShortCodeGenerator {

    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private static final SecureRandom random = new SecureRandom();

    public static String generate() {

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < 6; i++) {

            int index = random.nextInt(CHARACTERS.length());

            builder.append(CHARACTERS.charAt(index));
        }

        return builder.toString();
    }
}
