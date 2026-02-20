package com.scaler.splitwisefeb6.repositories;

import com.scaler.splitwisefeb6.models.Expense;
import com.scaler.splitwisefeb6.models.Group;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> 
{
    List<Expense> findAllByGroup(Group group);
}
