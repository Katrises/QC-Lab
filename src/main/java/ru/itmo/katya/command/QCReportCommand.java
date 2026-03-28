package ru.itmo.katya.command;

import ru.itmo.katya.QCStatus;
import ru.itmo.katya.base.QCCheck;
import ru.itmo.katya.base.QCPlan;
import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.Environment;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class QCReportCommand extends Command {

    public QCReportCommand() {
        super("qc_report", "отчёт по проверкам QC [--from YYYY-MM-DD] [--to YYYY-MM-DD]", false);
    }

    @Override
    public void execute(Environment env, String[] args) throws CommandArgsException {
        LocalDate from = null;
        LocalDate to = null;

        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("--from") && i + 1 < args.length) {
                try {
                    from = LocalDate.parse(args[i + 1]);
                } catch (DateTimeParseException e) {
                    System.out.println("Ошибка: неверный формат даты. Используйте YYYY-MM-DD");
                    return;
                }
                i++;
            } else if (args[i].equals("--to") && i + 1 < args.length) {
                try {
                    to = LocalDate.parse(args[i + 1]);
                } catch (DateTimeParseException e) {
                    System.out.println("Ошибка: неверный формат даты. Используйте YYYY-MM-DD");
                    return;
                }
                i++;
            } else {
                System.out.println("Ошибка: неизвестная опция " + args[i]);
                return;
            }
        }

        Collection<QCCheck> checks = env.getCheckManager().getAll();
        Map<String, int[]> stats = new HashMap<>();

        for (QCCheck check : checks) {
            // Фильтр по дате
            if (from != null && check.checkedAt != null) {
                LocalDate checkDate = check.checkedAt.atZone(java.time.ZoneId.systemDefault()).toLocalDate();
                if (checkDate.isBefore(from)) continue;
            }
            if (to != null && check.checkedAt != null) {
                LocalDate checkDate = check.checkedAt.atZone(java.time.ZoneId.systemDefault()).toLocalDate();
                if (checkDate.isAfter(to)) continue;
            }

            QCPlan plan = env.getPlanManager().get(check.planId);
            if (plan == null) continue;

            String paramName = plan.param.name;
            stats.putIfAbsent(paramName, new int[]{0, 0});
            int[] counts = stats.get(paramName);

            if (check.status == QCStatus.PASS) {
                counts[0]++;
            } else {
                counts[1]++;
            }
        }

        if (stats.isEmpty()) {
            System.out.println("Нет данных для отчёта");
            return;
        }

        System.out.println("Отчёт по проверкам QC:");
        for (Map.Entry<String, int[]> entry : stats.entrySet()) {
            System.out.printf("%s: PASS=%d FAIL=%d%n",
                    entry.getKey(), entry.getValue()[0], entry.getValue()[1]);
        }
    }
}
