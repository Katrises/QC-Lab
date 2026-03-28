package ru.itmo.katya.command;

import ru.itmo.katya.base.QCCheck;
import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.Environment;

import java.time.format.DateTimeFormatter;

public class QCCheckShowCommand extends Command {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public QCCheckShowCommand() {
        super("qc_check_show", "показать информацию о проверке QC", false);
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

        System.out.printf("QCCheck #%d%n", check.id);
        System.out.printf("sample_id: %d%n", check.sampleId);
        System.out.printf("plan_id: %d%n", check.planId);
        System.out.printf("value: %.2f %s%n", check.value, check.unit);
        System.out.printf("status: %s%n", check.status);
        System.out.printf("owner: %s%n", check.ownerUsername);
        System.out.printf("checked_at: %s%n", check.checkedAt != null ? DATE_FORMAT.format(check.checkedAt) : "N/A");
        System.out.printf("created_at: %s%n", DATE_FORMAT.format(check.createdAt));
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
