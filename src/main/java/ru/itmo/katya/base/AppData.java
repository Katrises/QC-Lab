package ru.itmo.katya.base;

import ru.itmo.katya.QCFrequency;
import ru.itmo.katya.manager.*;

import java.util.ArrayList;
import java.util.List;

public class AppData {

    public static void loadDemoData(MeasurementParamManager paramManager,
                                    QCCheckManager checkManager,
                                    QCLimitManager limitManager,
                                    QCPlanManager planManager,
                                    SampleManager sampleManager) {
        MeasurementParam ph = paramManager.add("PH", "Концентрация протонов водорода");
        MeasurementParam conductivity = paramManager.add("CONDUCTIVITY", "Электропроводность");
        MeasurementParam turbidity = paramManager.add("TURBIDITY", "Мутность");
        MeasurementParam nitrate = paramManager.add("NITRATE", "Нитраты");

        sampleManager.add();
        sampleManager.add();
        sampleManager.add();
        sampleManager.add();
        sampleManager.add();

        QCPlan plan1 = planManager.add("Water QC basic", ph, QCFrequency.DAILY, "SYSTEM");
        QCPlan plan2 = planManager.add("Conductivity control", conductivity, QCFrequency.WEEKLY, "SYSTEM");
        QCPlan plan3 = planManager.add("Turbidity check", turbidity, QCFrequency.EACH_SAMPLE, "SYSTEM");
        QCPlan plan4 = planManager.add("Nitrate monitoring", nitrate, QCFrequency.DAILY, "SYSTEM");

        limitManager.add(plan1.id, 6.5, 8.5);
        limitManager.add(plan2.id, 100.0, 600.0);
        limitManager.add(plan3.id, 0.0, 5.0);
        limitManager.add(plan4.id, 0.0, 50.0);

        checkManager.add(1, plan1.id, 7.2, "pH", "SYSTEM");
        checkManager.add(2, plan2.id, 350.0, "µS/cm", "SYSTEM");
        checkManager.add(3, plan3.id, 2.5, "NTU", "SYSTEM");
        checkManager.add(4, plan4.id, 25.0, "mg/L", "SYSTEM");
        checkManager.add(1, plan1.id, 7.8, "pH", "SYSTEM");
        checkManager.add(2, plan2.id, 550.0, "µS/cm", "SYSTEM");
        checkManager.add(3, plan3.id, 4.2, "NTU", "SYSTEM");
        checkManager.add(4, plan4.id, 45.0, "mg/L", "SYSTEM");

        recalcAllChecks(checkManager, limitManager);

        System.out.println("Демо-данные загружены");
    }

    private static void recalcAllChecks(QCCheckManager checkManager, QCLimitManager limitManager) {
        List<QCCheck> checksCopy = new ArrayList<>(checkManager.getAll());
        for (QCCheck check : checksCopy) {
            QCLimit limit = null;
            for (QCLimit l : limitManager.getAll()) {
                if (l.planId == check.planId) {
                    limit = l;
                    break;
                }
            }
            if (limit != null) {
                checkManager.recalcStatus(check.id, limit.minValue, limit.maxValue);
            }
        }
    }
}

