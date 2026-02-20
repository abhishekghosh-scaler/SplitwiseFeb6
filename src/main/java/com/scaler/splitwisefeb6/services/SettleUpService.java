package com.scaler.splitwisefeb6.services;

import com.scaler.splitwisefeb6.models.Transaction;

import java.util.List;

public interface SettleUpService
{
    List<Transaction> settleUpGroup(Long groupId);
    List<Transaction> settleUpUser(Long userId);
}
