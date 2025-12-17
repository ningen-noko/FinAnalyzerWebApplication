package org.github.finanalyzerwebapplication.controller.common;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PublicWelcomeController {

    @GetMapping("/")
    public String getWelcomePage() {
        return "public/welcome-page";
    }
}
