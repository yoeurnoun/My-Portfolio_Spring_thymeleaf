package com.portfolio.yoeurnoun_portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("name", "Yoeurn Oun");
        model.addAttribute("position", "Java & Core Banking Developer");

        model.addAttribute("description",
                "I am a software developer specializing in Java, " +
                        "Core Banking Development, and Application Support. " +
                        "I enjoy building reliable solutions and solving " +
                        "complex business problems.");

        return "index";
    }
}
