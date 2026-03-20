package com.craft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/consumer/home")
    public String consumerHome() {
        return "consumer/home";
    }

    @GetMapping("/merchant/home")
    public String merchantHome() {
        return "merchant/home";
    }

    @GetMapping("/admin/home")
    public String adminHome() {
        return "admin/home";
    }
}