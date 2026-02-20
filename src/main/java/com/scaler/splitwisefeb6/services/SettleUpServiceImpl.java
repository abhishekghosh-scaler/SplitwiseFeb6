package com.scaler.splitwisefeb6.services;

import com.scaler.splitwisefeb6.models.Expense;
import com.scaler.splitwisefeb6.models.Group;
import com.scaler.splitwisefeb6.models.Transaction;
import com.scaler.splitwisefeb6.repositories.ExpenseRepository;
import com.scaler.splitwisefeb6.repositories.GroupRepository;
import com.scaler.splitwisefeb6.strategies.SettleUpStrategy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SettleUpServiceImpl implements SettleUpService
{
    private final GroupRepository groupRepository;
    private final ExpenseRepository expenseRepository;
    private final SettleUpStrategy settleUpStrategy;

    public SettleUpServiceImpl(GroupRepository groupRepository, ExpenseRepository expenseRepository, SettleUpStrategy settleUpStrategy) {
        this.groupRepository = groupRepository;
        this.expenseRepository = expenseRepository;
        this.settleUpStrategy = settleUpStrategy;
    }

    @Override
    public List<Transaction> settleUpGroup(Long groupId)
    {
//        * 1. Validate if the groupId exists
        Optional<Group> groupOptional = groupRepository.findById(groupId);
        if (groupOptional.isEmpty())
        {
            throw new RuntimeException("Group not found");
        }

        Group group = groupOptional.get();

//        * 2. Get the list of expenses using the groupId
        List<Expense> expenses = expenseRepository.findAllByGroup(group);

//        * 3. Run the algorithm and get the list of suggested transactions
//        * 4. Return the list of transactions
        return settleUpStrategy.settleUp(expenses);
    }

    @Override
    public List<Transaction> settleUpUser(Long userId)
    {
        /*
        * 1. Validate if the userId exists
        * 2. Get the list of expenses from the repository using the userId
        * 3. Run the algorithm to get the list of suggested transactions
        * 4. Filter the transactions to get only the user transactions
        * 5. Return the filtered transactions
        * */
        return List.of();
    }
}
