package ru.itmo.katya.command;

import ru.itmo.katya.QCStatus;
import ru.itmo.katya.base.QCCheck;
import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.Environment;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class QCCheckListCommand extends Command {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public QCCheckListCommand() {
        super("qc_check_list", "показать проверки QC [--status PASS|FAIL] [--last N]", false);
    }

    @Override
    public void execute(Environment env, String[] args) throws CommandArgsException {
        String statusFilter = null;
        int lastFilter = Integer.MAX_VALUE;

        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("--status") && i + 1 < args.length) {
                statusFilter = args[i + 1].toUpperCase();
                try {
                    QCStatus.valueOf(statusFilter);
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка: неверный статус. Используйте PASS или FAIL");
                    return;
                }
                i++;
            } else if (args[i].equals("--last") && i + 1 < args.length) {
                try {
                    lastFilter = Integer.parseInt(args[i + 1]);
                    if (lastFilter <= 0) {
                        System.out.println("Ошибка: --last должно быть положительным числом");
                        return;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: --last должно быть числом");
                    return;
                }
                i++;
            } else {
                System.out.println("Ошибка: неизвестная опция " + args[i]);
                return;
            }
        }

        List<QCCheck> checks;
        if (statusFilter != null) {
            checks = env.getCheckManager().getByStatus(QCStatus.valueOf(statusFilter));
        } else {
            checks = env.getCheckManager().getAll().stream().toList();
        }

        if (checks.isEmpty()) {
            System.out.println("Проверки QC отсутствуют");
            return;
        }

        System.out.printf("%-5s %-8s %-5s %-10s %-8s %-6s %-16s%n",
                "ID", "Sample", "Plan", "Value", "Unit", "Status", "Time");
        System.out.println("-------------------------------------------------------------------");

        checks.stream()
                .limit(lastFilter)
                .forEach(c -> {
                    String time = c.checkedAt != null ?
                            DATE_FORMAT.format(c.checkedAt) : "N/A";
                    System.out.printf("%-5d %-8d %-5d %-10.2f %-8s %-6s %-16s%n",
                            c.id, c.sampleId, c.planId,
                            c.value, c.unit, c.status, time);
                });
    }

}
