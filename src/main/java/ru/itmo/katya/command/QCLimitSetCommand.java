package ru.itmo.katya.command;

import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.Environment;

import java.util.Scanner;

public class QCLimitSetCommand extends Command {

    public QCLimitSetCommand() {
        super("qc_limit_set", "задать пределы для плана (интерактивно)", true);
    }

    @Override
    public void execute(Environment env, String[] args) throws CommandArgsException {
    }

    @Override
    public void additionalInput(Environment environment, Scanner scanner) {
        try {
            System.out.print("Введите id плана: ");
            long planId = Long.parseLong(scanner.nextLine().trim());

            if (!environment.getPlanManager().exists(planId)) {
                System.out.println("Ошибка: план не найден");
                return;
            }

            System.out.print("Min: ");
            double min = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Max: ");
            double max = Double.parseDouble(scanner.nextLine().trim());

            if (min > max) {
                System.out.println("Ошибка: min не может быть больше max");
                return;
            }

            environment.getLimitManager().add(planId, min, max);
            System.out.println("OK");

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: min и max должны быть числами");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
