package com.craft.controller;

import com.craft.entity.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);

        switch (user.getRole()) {
            case "consumer":
                return "consumer/home";
            case "merchant":
                return "merchant/home";
            case "admin":
                return "admin/home";
            default:
                return "redirect:/";
        }
    }
}