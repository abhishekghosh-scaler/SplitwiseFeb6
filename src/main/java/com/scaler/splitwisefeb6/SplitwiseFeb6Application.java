package com.scaler.splitwisefeb6;

import com.scaler.splitwisefeb6.commands.CommandExecutor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class SplitwiseFeb6Application implements CommandLineRunner
{
    @Autowired
    private CommandExecutor commandExecutor;
    private Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        SpringApplication.run(SplitwiseFeb6Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception
    {
        String input = scanner.nextLine();
        commandExecutor.execute(input);
    }
}
