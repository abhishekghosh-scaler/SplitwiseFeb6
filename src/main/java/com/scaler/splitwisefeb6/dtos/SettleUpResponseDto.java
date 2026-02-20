package com.scaler.splitwisefeb6.dtos;

import com.scaler.splitwisefeb6.models.Transaction;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SettleUpResponseDto
{
    private List<Transaction> settledUpExpenses;
    private ResponseStatus status;
    private String failureMessage;
}
