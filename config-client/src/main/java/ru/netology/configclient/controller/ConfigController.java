package ru.netology.configclient.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigController {

    @Value("${message:Default message}")
    private String message;

    @Value("${app.name:Default App Name}")
    private String appName;

    @GetMapping("/config")
    public String getConfig() {
        return String.format(
                "Message from config server: %s%nApplication name: %s",
                message, appName
        );
    }

    @GetMapping("/message")
    public String getMessage() {
        return message;
    }
}