package ru.itmo.katya.command;

import ru.itmo.katya.QCFrequency;
import ru.itmo.katya.base.MeasurementParam;
import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.Environment;

public class QCPlanUpdateCommand extends Command {

    public QCPlanUpdateCommand() {
        super("qc_plan_update", "обновить план QC <plan_id> field=value ...", false);
    }

    @Override
    public void execute(Environment env, String[] args) throws CommandArgsException {
        if (args.length < 2) {
            System.out.println("Ошибка: укажите id и поля для обновления");
            return;
        }

        long planId;
        try {
            planId = Long.parseLong(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: id должен быть числом");
            return;
        }

        if (!env.getPlanManager().exists(planId)) {
            System.out.println("Ошибка: план не найден");
            return;
        }

        String newName = null;
        MeasurementParam newParam = null;
        QCFrequency newFrequency = null;

        for (int i = 1; i < args.length; i++) {
            String[] parts = args[i].split("=", 2);
            if (parts.length != 2) {
                System.out.println("Ошибка: неверный формат. Используйте field=value");
                return;
            }

            String field = parts[0].toLowerCase();
            String value = parts[1];

            switch (field) {
                case "name":
                    if (value == null || value.trim().isEmpty()) {
                        System.out.println("Ошибка: имя не может быть пустым");
                        return;
                    }
                    newName = value;
                    break;
                case "param":
                    newParam = env.getParamManager().getByName(value.toUpperCase());
                    if (newParam == null) {
                        System.out.println("Ошибка: неизвестный параметр");
                        return;
                    }
                    break;
                case "frequency":
                    try {
                        newFrequency = QCFrequency.valueOf(value.toUpperCase());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Ошибка: частота только EACH_SAMPLE, DAILY, WEEKLY");
                        return;
                    }
                    break;
                default:
                    System.out.println("Ошибка: неизвестное поле '" + field + "'");
                    return;
            }
        }

        env.getPlanManager().update(planId, newName, newParam, newFrequency);
        System.out.println("OK");
    }

    @Override
    public void checkArgs(String[] args) throws CommandArgsException {
        if (args.length < 2) {
            throw new CommandArgsException("Укажите id и поля для обновления");
        }
    }
}
