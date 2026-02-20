package com.scaler.splitwisefeb6.strategies;

import com.scaler.splitwisefeb6.models.Expense;
import com.scaler.splitwisefeb6.models.Transaction;

import java.util.List;

public interface SettleUpStrategy
{
    List<Transaction> settleUp(List<Expense> expenses);
}
