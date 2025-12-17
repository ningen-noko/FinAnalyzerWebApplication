package org.github.finanalyzerwebapplication.controller.secured;

import org.github.finanalyzerwebapplication.entity.User;
import org.github.finanalyzerwebapplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/control-panel")
public class PrivateControlPanelController {

    private final UserService userService;

    @Autowired
    public PrivateControlPanelController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String getControlPanelPage(Model model) {
        User user = userService.getCurrentUser();

        model.addAttribute("firstName", user.getFirstName());
        model.addAttribute("lastName", user.getLastName());

        return "private/control-panel-page";
    }
}

