package com.scaler.splitwisefeb6.commands;

public interface Command
{
    Boolean validate(String input);
    void execute(String input);
}
