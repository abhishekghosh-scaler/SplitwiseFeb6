package com.scaler.splitwisefeb6.strategies;

import com.scaler.splitwisefeb6.models.Expense;
import com.scaler.splitwisefeb6.models.Transaction;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GeneralSettleUpStrategy implements SettleUpStrategy{
    @Override
    public List<Transaction> settleUp(List<Expense> expenses)
    {
        return List.of();
    }
}
