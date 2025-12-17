package org.github.finanalyzerwebapplication.repository;

import org.github.finanalyzerwebapplication.entity.Income;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncomeRepository extends JpaRepository<Income, Integer> {
}
