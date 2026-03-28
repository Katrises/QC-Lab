package ru.itmo.katya.command;

import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.Environment;

import java.util.Scanner;

public class QCCheckAddCommand extends Command {

    public QCCheckAddCommand() {
        super("qc_check_add", "создать проверку QC для образца", true);
    }

    @Override
    public void execute(Environment env, String[] args) throws CommandArgsException {
    }

    @Override
    public void additionalInput(Environment environment, Scanner scanner) {
        try {
            System.out.print("sample_id: ");
            long sampleId = Long.parseLong(scanner.nextLine().trim());

            System.out.print("plan_id: ");
            long planId = Long.parseLong(scanner.nextLine().trim());

            if (!environment.getSampleManager().exists(sampleId)) {
                System.out.println("Ошибка: образец не найден");
                return;
            }
            if (!environment.getPlanManager().exists(planId)) {
                System.out.println("Ошибка: план не найден");
                return;
            }

            System.out.print("Значение: ");
            double value = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Единицы: ");
            String unit = scanner.nextLine().trim();
            if (unit.isEmpty()) {
                System.out.println("Ошибка: unit не может быть пустым");
                return;
            }

            environment.getCheckManager().add(sampleId, planId, value, unit, "SYSTEM");
            System.out.println("OK");

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: значение должно быть числом");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
