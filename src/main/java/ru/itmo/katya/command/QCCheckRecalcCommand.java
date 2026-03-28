package ru.itmo.katya.command;

import ru.itmo.katya.base.QCCheck;
import ru.itmo.katya.base.QCLimit;
import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.Environment;

import java.util.Collection;

public class QCCheckRecalcCommand extends Command {

    public QCCheckRecalcCommand() {
        super("qc_check_recalc", "пересчитать статус проверки", false);
    }

    @Override
    public void execute(Environment env, String[] args) throws CommandArgsException {
        if (args.length < 1) {
            System.out.println("Ошибка: укажите id проверки");
            return;
        }

        long checkId;
        try {
            checkId = Long.parseLong(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: id должен быть числом");
            return;
        }

        QCCheck check = env.getCheckManager().get(checkId);
        if (check == null) {
            System.out.println("Ошибка: проверка не найдена");
            return;
        }

        Collection<QCLimit> limits = env.getLimitManager().getAll();
        QCLimit planLimit = null;
        for (QCLimit limit : limits) {
            if (limit.planId == check.planId) {
                planLimit = limit;
                break;
            }
        }

        if (planLimit == null) {
            System.out.println("Ошибка: для этого плана не заданы пределы");
            return;
        }

        env.getCheckManager().recalcStatus(checkId, planLimit.minValue, planLimit.maxValue);

        QCCheck updatedCheck = env.getCheckManager().get(checkId);
        System.out.println("OK status=" + updatedCheck.status);
    }

    @Override
    public void checkArgs(String[] args) throws CommandArgsException {
        if (args.length < 1) {
            throw new CommandArgsException("Укажите id проверки");
        }
        if (args.length > 1) {
            throw new CommandArgsException("Слишком много аргументов");
        }
    }
}
