package dev.jeetgr.url_shortener;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableCaching
@EnableAsync
public class UrlShortenerApplication {

    public static void main(String[] args) {
        System.out.println(TimeZone.getDefault().getID());
        SpringApplication.run(UrlShortenerApplication.class, args);
    }
}
