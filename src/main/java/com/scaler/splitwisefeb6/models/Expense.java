package com.scaler.splitwisefeb6.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Expense extends BaseModel
{
    private String description;

    @ManyToMany
    private List<User> users;

    @ManyToOne
    private Group group;

    @Enumerated(EnumType.STRING)
    private ExpenseType expenseType;

    @OneToMany(mappedBy = "expense")
    private List<UserExpense> userExpenses;
}
