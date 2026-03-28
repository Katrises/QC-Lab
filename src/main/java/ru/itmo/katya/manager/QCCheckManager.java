package ru.itmo.katya.manager;

import ru.itmo.katya.QCStatus;
import ru.itmo.katya.base.QCCheck;
import ru.itmo.katya.validation.QCCheckValidation;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

public class QCCheckManager {

    private final Set<QCCheck> collection = new HashSet<>();
    private long nextId = 1;
    private final QCCheckValidation validation = new QCCheckValidation();
    private final SampleManager sampleManager;
    private final QCPlanManager planManager;

    public QCCheckManager(SampleManager sampleManager, QCPlanManager planManager) {
        this.sampleManager = sampleManager;
        this.planManager = planManager;
    }

    private long generateId() {
        return nextId++;
    }

    public QCCheck add(long sampleId, long planId, double value, String unit, String ownerUsername) {
        long id = generateId();
        Instant now = Instant.now();

        QCCheck check = new QCCheck(id, sampleId, planId, value, unit, QCStatus.PASS,
                ownerUsername, now, now);

        validation.validate(check, planManager, sampleManager);
        collection.add(check);
        System.out.println("OK check_id=" + id);
        return check;
    }

    public QCCheck get(long id) {
        return collection.stream()
                .filter(c -> c.id == id)
                .findFirst()
                .orElse(null);
    }

    public Collection<QCCheck> getAll() {
        return Collections.unmodifiableCollection(collection);
    }

    public boolean exists(long id) {
        return get(id) != null;
    }

    public void remove(long id) {
        collection.removeIf(c -> c.id == id);
    }

    public void recalcStatus(long id, double minValue, double maxValue) {
        QCCheck check = get(id);
        if (check == null) {
            throw new IllegalArgumentException("Проверка с id=" + id + " не найдена");
        }
        collection.remove(check);

        QCStatus newStatus = (check.value >= minValue && check.value <= maxValue)
                ? QCStatus.PASS : QCStatus.FAIL;
        check.status = newStatus;

        collection.add(check);
        System.out.println("OK status=" + newStatus);
    }

    public List<QCCheck> getByStatus(QCStatus status) {
        return collection.stream()
                .filter(c -> c.status == status)
                .sorted((a, b) -> b.checkedAt.compareTo(a.checkedAt))
                .collect(Collectors.toList());
    }

    public List<QCCheck> getLastN(int n) {
        return collection.stream()
                .sorted((a, b) -> b.checkedAt.compareTo(a.checkedAt))
                .limit(n)
                .collect(Collectors.toList());
    }

    public void clear() {
        collection.clear();
    }

    public int size() {
        return collection.size();
    }
}