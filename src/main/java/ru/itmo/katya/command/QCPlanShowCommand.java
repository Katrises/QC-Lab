package ru.itmo.katya.command;

import ru.itmo.katya.base.QCLimit;
import ru.itmo.katya.base.QCPlan;
import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.Environment;

import java.time.format.DateTimeFormatter;
import java.util.Collection;

public class QCPlanShowCommand extends Command {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public QCPlanShowCommand() {
        super("qc_plan_show", "показать информацию о плане QC", false);
    }

    @Override
    public void execute(Environment env, String[] args) throws CommandArgsException {
        if (args.length < 1) {
            System.out.println("Ошибка: укажите id плана");
            return;
        }

        long planId;
        try {
            planId = Long.parseLong(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: id должен быть числом");
            return;
        }

        QCPlan plan = env.getPlanManager().get(planId);
        if (plan == null) {
            System.out.println("Ошибка: план не найден");
            return;
        }

        System.out.printf("QCPlan #%d%n", plan.id);
        System.out.printf("name: %s%n", plan.name);
        System.out.printf("param: %s%n", plan.param.name);
        System.out.printf("frequency: %s%n", plan.frequency);
        System.out.printf("owner: %s%n", plan.ownerUsername);
        System.out.printf("created: %s%n", DATE_FORMAT.format(plan.createdAt));
        System.out.printf("updated: %s%n", DATE_FORMAT.format(plan.updatedAt));


        Collection<QCLimit> limits = env.getLimitManager().getAll();
        for (QCLimit limit : limits) {
            if (limit.planId == planId) {
                System.out.printf("limits: %.2f .. %.2f%n", limit.minValue, limit.maxValue);
                break;
            }
        }
    }

    @Override
    public void checkArgs(String[] args) throws CommandArgsException {
        if (args.length < 1) {
            throw new CommandArgsException("Укажите id плана");
        }
        if (args.length > 1) {
            throw new CommandArgsException("Слишком много аргументов");
        }
    }
}
