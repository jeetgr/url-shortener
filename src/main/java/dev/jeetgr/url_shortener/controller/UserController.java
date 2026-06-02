package dev.jeetgr.url_shortener.controller;

import dev.jeetgr.url_shortener.entity.User;
import dev.jeetgr.url_shortener.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public User create() {
        return userService.createUser();
    }
}
