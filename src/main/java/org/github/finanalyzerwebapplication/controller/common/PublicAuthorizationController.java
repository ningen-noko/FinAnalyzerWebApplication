package org.github.finanalyzerwebapplication.controller.common;

import org.github.finanalyzerwebapplication.entity.User;
import org.github.finanalyzerwebapplication.entity.UserRole;
import org.github.finanalyzerwebapplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PublicAuthorizationController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public PublicAuthorizationController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/registration")
    public String getRegistrationPage() {
        return "public/authorization/registration-page";
    }

    @GetMapping("/login")
    public String getLoginPage(Model model, @RequestParam(required = false) String error) {
        if (error != null) {
            model.addAttribute("isAuthenticationFailed", true);
        }
        return "public/authorization/login-page";
    }

    @PostMapping("/registration")
    public String createUserAccount( @RequestParam String firstName,
                                     @RequestParam String lastName,
                                     @RequestParam String phoneNumber,
                                     @RequestParam String email,
                                     @RequestParam String password) {
        String encodedPassword = passwordEncoder.encode(password);
        userService.save(new User(firstName, lastName, email, phoneNumber, encodedPassword, UserRole.USER));
        return "redirect:/";
    }
}
