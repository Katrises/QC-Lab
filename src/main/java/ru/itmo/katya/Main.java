package ru.itmo.katya;

import ru.itmo.katya.base.AppData;
import ru.itmo.katya.command.*;
import ru.itmo.katya.interpreter.CommandInterpreter;
import ru.itmo.katya.interpreter.Environment;
import ru.itmo.katya.manager.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MeasurementParamManager paramManager = new MeasurementParamManager();
        SampleManager sampleManager = new SampleManager();
        QCPlanManager planManager = new QCPlanManager();
        QCLimitManager limitManager = new QCLimitManager(planManager);
        QCCheckManager checkManager = new QCCheckManager(sampleManager, planManager);

        Environment environment = new Environment(paramManager, checkManager, limitManager, planManager, sampleManager);

        Scanner scanner = new Scanner(System.in);
        CommandInterpreter interpreter = new CommandInterpreter(environment, scanner);

        interpreter.register(new HelpCommand(interpreter));
        interpreter.register(new ExitCommand());
        interpreter.register(new QCPlanCreateCommand());
        interpreter.register(new QCPlanListCommand());
        interpreter.register(new QCPlanShowCommand());
        interpreter.register(new QCPlanUpdateCommand());
        interpreter.register(new QCLimitSetCommand());
        interpreter.register(new QCCheckAddCommand());
        interpreter.register(new QCCheckListCommand());
        interpreter.register(new QCCheckShowCommand());
        interpreter.register(new QCCheckRecalcCommand());
        interpreter.register(new QCReportCommand());

        AppData.loadDemoData(paramManager, checkManager, limitManager, planManager, sampleManager);

        System.out.println("=== Система контроля качества (QC) ===");
        System.out.println("Введите help для списка команд");
        System.out.println();
        interpreter.run();
    }
}
