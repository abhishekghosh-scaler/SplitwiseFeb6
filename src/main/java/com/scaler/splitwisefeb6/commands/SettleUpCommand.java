package com.scaler.splitwisefeb6.commands;

import com.scaler.splitwisefeb6.controllers.SettleUpController;
import com.scaler.splitwisefeb6.dtos.ResponseStatus;
import com.scaler.splitwisefeb6.dtos.SettleUpGroupRequestDto;
import com.scaler.splitwisefeb6.dtos.SettleUpResponseDto;
import com.scaler.splitwisefeb6.models.Transaction;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class SettleUpCommand implements Command
{
    private final SettleUpController settleUpController;
    public SettleUpCommand(SettleUpController settleUpController)
    {
        this.settleUpController = settleUpController;
    }

    //SettleUp g1
    @Override
    public Boolean validate(String input)
    {
        List<String> tokens = Arrays.asList(input.split(" "));
        return tokens.size() == 2 || tokens.get(0).equalsIgnoreCase(CommandRegistry.SettleUpGroup);
    }

    @Override
    public void execute(String input)
    {
        List<String> tokens = Arrays.asList(input.split(" "));
        SettleUpGroupRequestDto settleUpGroupRequestDto = new SettleUpGroupRequestDto();
        settleUpGroupRequestDto.setGroupId(Long.parseLong(tokens.get(1)));
        SettleUpResponseDto settleUpResponseDto = settleUpController.settleUpGroup(settleUpGroupRequestDto);
        if(settleUpResponseDto.getStatus().equals(ResponseStatus.SUCCESS))
        {
            List<Transaction> transactions = settleUpResponseDto.getSettledUpExpenses();
            for (Transaction transaction : transactions)
            {
                System.out.println(transaction.getFrom() + " needs to pay "
                + transaction.getTo() + " a total amount of " + transaction.getAmount());
            }
        }
    }
}
