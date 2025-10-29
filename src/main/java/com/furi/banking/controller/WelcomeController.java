package com.furi.banking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/info")
public class WelcomeController {
    @GetMapping ("/welcome")
    public String welcome() {
        return "Witamy w aplikacji bankowej!";
    }

}
