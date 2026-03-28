package ru.itmo.katya.command;

import ru.itmo.katya.base.MeasurementParam;
import ru.itmo.katya.base.QCPlan;
import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.Environment;

import java.util.Collection;

public class QCPlanListCommand extends Command {

    public QCPlanListCommand() {
        super("qc_plan_list", "вывести список планов QC [--param PARAM]", false);
    }

    @Override
    public void execute(Environment env, String[] args) throws CommandArgsException {
        String paramFilter = null;

        if (args.length > 0) {
            if (args[0].equals("--param") && args.length >= 2) {
                paramFilter = args[1].toUpperCase();

                MeasurementParam param = env.getParamManager().getByName(paramFilter);
                if (param == null) {
                    System.out.println("Ошибка: неизвестный параметр");
                    return;
                }
            } else {
                System.out.println("Ошибка: неизвестная опция");
                return;
            }
        }

        Collection<QCPlan> plans = env.getPlanManager().getAll();

        if (plans.isEmpty()) {
            System.out.println("Планы QC отсутствуют");
            return;
        }

        System.out.printf("%-5s %-25s %-15s %-10s%n", "ID", "Name", "Param", "Frequency");
        System.out.println("------------------------------------------------------------");

        for (QCPlan plan : plans) {
            if (paramFilter == null || plan.param.name.equalsIgnoreCase(paramFilter)) {
                String name = plan.name.length() > 23 ? plan.name.substring(0, 20) + "..." : plan.name;
                System.out.printf("%-5d %-25s %-15s %-10s%n",
                        plan.id, name, plan.param.name, plan.frequency);
            }
        }
    }

    @Override
    public void checkArgs(String[] args) throws CommandArgsException {
        if (args.length > 2) {
            throw new CommandArgsException("Слишком много аргументов");
        }
        if (args.length >= 2 && !args[0].equals("--param")) {
            throw new CommandArgsException("Неизвестная опция: " + args[0]);
        }
    }
}
