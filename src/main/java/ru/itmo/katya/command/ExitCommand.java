package ru.itmo.katya.command;

import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.Environment;

public class ExitCommand extends Command {
    public ExitCommand() {
        super("exit", "завершить программу", false);
    }

    @Override
    public void execute(Environment env, String[] args) throws CommandArgsException {
        System.out.println("Завершение программы...");
        System.exit(0);
    }
}
