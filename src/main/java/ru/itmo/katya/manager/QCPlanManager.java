package ru.itmo.katya.manager;

import ru.itmo.katya.QCFrequency;
import ru.itmo.katya.base.MeasurementParam;
import ru.itmo.katya.base.QCPlan;
import ru.itmo.katya.validation.QCPlanValidation;

import java.time.Instant;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class QCPlanManager {

    private final Set<QCPlan> collection = new HashSet<>();
    private long nextId = 1;
    private final QCPlanValidation validation = new QCPlanValidation();
    private final Instant initializationDate = Instant.now();

    private long generateId() {
        return nextId++;
    }

    public QCPlan add(String name, MeasurementParam param, QCFrequency frequency, String ownerUsername) {
        long id = generateId();
        QCPlan plan = new QCPlan(id, name, param, frequency, ownerUsername);
        validation.validate(plan);
        collection.add(plan);
        System.out.println("OK plan_id=" + id);
        return plan;
    }

    public QCPlan get(long id) {
        return collection.stream()
                .filter(p -> p.id == id)
                .findFirst()
                .orElse(null);
    }

    public Collection<QCPlan> getAll() {
        return Collections.unmodifiableCollection(collection);
    }

    public boolean exists(long id) {
        return get(id) != null;
    }

    public void remove(long id) {
        collection.removeIf(p -> p.id == id);
    }

    public void update(long id, String name, MeasurementParam param, QCFrequency frequency) {
        QCPlan plan = get(id);
        if (plan == null) {
            throw new IllegalArgumentException("План с id=" + id + " не найден");
        }
        collection.remove(plan);
        if (name != null) plan.name = name;
        if (param != null) plan.param = param;
        if (frequency != null) plan.frequency = frequency;
        plan.updatedAt = Instant.now();
        validation.validate(plan);
        collection.add(plan);
        System.out.println("OK plan " + id + " updated");
    }

    public void clear() {
        collection.clear();
    }

    public int size() {
        return collection.size();
    }

    public String getInfo() {
        return String.format("Тип коллекции: %s%nДата инициализации: %s%nКоличество элементов: %d",
                collection.getClass().getSimpleName(), initializationDate, size());
    }
}
