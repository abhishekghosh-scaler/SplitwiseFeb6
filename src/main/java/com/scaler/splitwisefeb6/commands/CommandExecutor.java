package com.scaler.splitwisefeb6.commands;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CommandExecutor
{
    private List<Command> commands;

    @Autowired
    private SettleUpCommand settleUpCommand;

    public CommandExecutor()
    {
        this.commands = new ArrayList<>();
        commands.add(settleUpCommand);
        // commands.add(registerCommand);
        // commands.add(addUserToGroupCommand);
    }

    public void addCommand(Command command)
    {
        commands.add(command);
    }

    public void execute(String input)
    {
        for (Command command : commands)
        {
            if(command.validate(input))
            {
                command.execute(input);
                break;
            }
        }
    }
}
