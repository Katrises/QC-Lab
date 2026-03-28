package ru.itmo.katya.command;

import ru.itmo.katya.QCFrequency;
import ru.itmo.katya.base.MeasurementParam;
import ru.itmo.katya.interpreter.Command;
import ru.itmo.katya.interpreter.CommandArgsException;
import ru.itmo.katya.interpreter.Environment;


import java.util.Scanner;

public class QCPlanCreateCommand extends Command {
    public QCPlanCreateCommand() {
        super("qc_plan_create", "создать план QC (интерактивно)", true);
    }

    @Override
    public void execute(Environment env, String[] args) throws CommandArgsException {
    }

    @Override
    public void additionalInput(Environment environment, Scanner scanner) {
        try {
            System.out.print("Название плана: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Ошибка: имя не может быть пустым");
                return;
            }

            System.out.print("Параметр (PH, CONDUCTIVITY, TURBIDITY, NITRATE): ");
            String paramName = scanner.nextLine().trim().toUpperCase();
            MeasurementParam param = environment.getParamManager().getByName(paramName);
            if (param == null) {
                System.out.println("Ошибка: неизвестный параметр");
                return;
            }

            System.out.print("Частота (EACH_SAMPLE, DAILY, WEEKLY): ");
            String freqName = scanner.nextLine().trim().toUpperCase();
            QCFrequency frequency;
            try {
                frequency = QCFrequency.valueOf(freqName);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: частота только EACH_SAMPLE, DAILY, WEEKLY");
                return;
            }

            environment.getPlanManager().add(name, param, frequency, "SYSTEM");
            System.out.println("OK");

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

}


