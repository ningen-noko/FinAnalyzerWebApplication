package org.github.finanalyzerwebapplication.service;

import org.github.finanalyzerwebapplication.entity.Income;
import org.github.finanalyzerwebapplication.entity.User;
import org.github.finanalyzerwebapplication.entity.dto.IncomeContainerDto;
import org.github.finanalyzerwebapplication.repository.IncomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class IncomeService {
    private final IncomeRepository incomeRepository;
    private final UserService userService;

    @Autowired
    public IncomeService(IncomeRepository incomeRepository, UserService userService) {
        this.incomeRepository = incomeRepository;
        this.userService = userService;
    }

    public IncomeContainerDto findAllIncome() {
        User user = userService.getCurrentUser();
        List<Income> allIncomes = user.getIncomes()
                .stream().sorted(Comparator.comparingInt(Income::getId))
                .collect(Collectors.toList());
        double sum = sumAllIncomes(allIncomes);

        return new IncomeContainerDto(user, allIncomes, sum);
    }

    public void save(Income income) {
        incomeRepository.save(income);
    }

    private double sumAllIncomes(List<Income> incomes) {
        double sum = 0;
        for(Income income : incomes) {
            sum += income.getSum();
        }
        return sum;
    }
}
