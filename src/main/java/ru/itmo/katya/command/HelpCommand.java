package ru.itmo.katya.command;

import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.CommandInterpreter;
import ru.itmo.katya.interpreter.Environment;

public class HelpCommand extends Command {

    private final CommandInterpreter interpreter;
    public HelpCommand(CommandInterpreter interpreter) {
        super("help", "вывести справку по доступным командам", false);
        this.interpreter = interpreter;
    }

    @Override
    public void execute(Environment env, String[] args) throws CommandArgsException {
        System.out.println("Доступные команды:");
        System.out.println("------------------------------------------------------------");
        for (Command cmd : interpreter.getCommands().values()) {
            System.out.printf("%-25s - %s%n", cmd.getName(), cmd.getHelp());
        }
    }

}
