package org.github.finanalyzerwebapplication.controller.secured;

import org.github.finanalyzerwebapplication.entity.FrequencyOfIncome;
import org.github.finanalyzerwebapplication.entity.Income;
import org.github.finanalyzerwebapplication.entity.SourcesOfIncome;
import org.github.finanalyzerwebapplication.entity.User;
import org.github.finanalyzerwebapplication.entity.dto.IncomeContainerDto;
import org.github.finanalyzerwebapplication.service.IncomeService;
import org.github.finanalyzerwebapplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
@RequestMapping("/income")
public class PrivateIncomeController {

    private final IncomeService incomeService;
    private final UserService userService;

    @Autowired
    public PrivateIncomeController(IncomeService incomeService, UserService userService) {
        this.incomeService = incomeService;
        this.userService = userService;
    }

    @GetMapping
    public String getIncomePage(Model model) {
        User user = userService.getCurrentUser();
        IncomeContainerDto incomeContainerDto = incomeService.findAllIncome();

        model.addAttribute("firstName", user.getFirstName());
        model.addAttribute("lastName", user.getLastName());
        model.addAttribute("allIncome", incomeContainerDto.getIncomes());
        model.addAttribute("sumAllIncomes", incomeContainerDto.getSumAllIncomes());
        return "private/income-page";
    }

    @PostMapping("/add-income")
    public String addIncome(@RequestParam SourcesOfIncome source,
                            @RequestParam double sum,
                            @RequestParam LocalDate date,
                            @RequestParam FrequencyOfIncome frequency,
                            @RequestParam String description) {
        incomeService.save(new Income(source, sum, date, frequency, description, userService.getCurrentUser()));
        return "redirect:/income";
    }
}
