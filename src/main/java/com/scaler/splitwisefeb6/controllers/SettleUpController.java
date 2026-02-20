package com.scaler.splitwisefeb6.controllers;

import com.scaler.splitwisefeb6.dtos.ResponseStatus;
import com.scaler.splitwisefeb6.dtos.SettleUpGroupRequestDto;
import com.scaler.splitwisefeb6.dtos.SettleUpResponseDto;
import com.scaler.splitwisefeb6.dtos.SettleUpUserRequestDto;
import com.scaler.splitwisefeb6.models.Transaction;
import com.scaler.splitwisefeb6.services.SettleUpService;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class SettleUpController
{
    private final SettleUpService settleUpService;

    public SettleUpController(SettleUpService settleUpService) {
        this.settleUpService = settleUpService;
    }

    public SettleUpResponseDto settleUpGroup(SettleUpGroupRequestDto settleUpGroupRequestDto)
    {
        SettleUpResponseDto settleUpResponseDto = new SettleUpResponseDto();
        try
        {
            List<Transaction> transactions =
                    settleUpService.settleUpGroup(settleUpGroupRequestDto.getGroupId());
            settleUpResponseDto.setSettledUpExpenses(transactions);
            settleUpResponseDto.setStatus(ResponseStatus.SUCCESS);
        }catch (Exception ex)
        {
            settleUpResponseDto.setStatus(ResponseStatus.FAILURE);
            settleUpResponseDto.setFailureMessage(ex.getMessage());
        }
        return settleUpResponseDto;
    }

    public SettleUpResponseDto settleUpUser(SettleUpUserRequestDto settleUpUserRequestDto)
    {
        return null;
    }
}
