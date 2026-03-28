package ru.itmo.katya.manager;

import ru.itmo.katya.base.QCLimit;
import ru.itmo.katya.validation.QCLimitValidation;

import java.time.Instant;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class QCLimitManager {

    private final Set<QCLimit> collection = new HashSet<>();
    private long nextId = 1;
    private final QCLimitValidation validation = new QCLimitValidation();
    private final QCPlanManager planManager;

    public QCLimitManager(QCPlanManager planManager) {
        this.planManager = planManager;
    }

    private long generateId() {
        return nextId++;
    }

    public QCLimit add(long planId, double minValue, double maxValue) {
        long id = generateId();
        Instant now = Instant.now();

        QCLimit limit = new QCLimit(id, planId, minValue, maxValue, now);
        validation.validate(limit, planManager);
        collection.add(limit);
        System.out.println("OK limits set for plan " + planId);
        return limit;
    }

    public QCLimit get(long id) {
        return collection.stream()
                .filter(l -> l.id == id)
                .findFirst()
                .orElse(null);
    }

    public QCLimit getByPlanId(long planId) {
        return collection.stream()
                .filter(l -> l.planId == planId)
                .findFirst()
                .orElse(null);
    }

    public Collection<QCLimit> getAll() {
        return Collections.unmodifiableCollection(collection);
    }

    public boolean exists(long id) {
        return get(id) != null;
    }

    public void remove(long id) {
        collection.removeIf(l -> l.id == id);
    }

    public void update(long planId, double minValue, double maxValue) {
        QCLimit limit = getByPlanId(planId);
        if (limit == null) {
            add(planId, minValue, maxValue);
            return;
        }
        collection.remove(limit);
        limit.minValue = minValue;
        limit.maxValue = maxValue;
        limit.updatedAt = Instant.now();
        validation.validate(limit, planManager);
        collection.add(limit);
        System.out.println("OK limits updated for plan " + planId);
    }

    public void clear() {
        collection.clear();
    }

    public int size() {
        return collection.size();
    }
}
