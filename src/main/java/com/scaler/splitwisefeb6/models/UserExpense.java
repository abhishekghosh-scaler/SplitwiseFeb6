package com.scaler.splitwisefeb6.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class UserExpense extends BaseModel
{
    @OneToOne
    private User user;

    @ManyToOne
    private Expense expense;

    private double amount;

    @Enumerated(EnumType.ORDINAL)
    private UserExpenseType type;
}
