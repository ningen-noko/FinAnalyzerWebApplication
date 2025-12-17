package org.github.finanalyzerwebapplication.entity.dto;

import org.github.finanalyzerwebapplication.entity.Income;
import org.github.finanalyzerwebapplication.entity.User;

import java.util.List;

public class IncomeContainerDto {
    private final User user;
    private final List<Income> allIncomes;
    private final double sumAllIncomes;

    public IncomeContainerDto(User user, List<Income> allIncomes, double sumAllIncomes) {
        this.user = user;
        this.allIncomes = allIncomes;
        this.sumAllIncomes = sumAllIncomes;
    }

    public User getUser() {
        return user;
    }

    public List<Income> getIncomes() {
        return allIncomes;
    }

    public double getSumAllIncomes() {
        return sumAllIncomes;
    }
}
