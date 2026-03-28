package ru.itmo.katya.base;

import ru.itmo.katya.QCStatus;

import java.time.Instant;
import java.util.Objects;

public final class QCCheck {
    // Уникальный номер проверки. Программа назначает сама.
    public long id;
    // Какой образец проверяли (id образца).
// Должен ссылаться на реально существующий Sample.
    public long sampleId;
    // По какому плану проверяем (id плана).
// Должен ссылаться на реально существующий QCPlan.
    public long planId;
    // Значение измерения для QC (число).
    public double value;
    // Единицы (например "pH"). Нельзя пустое. До 16 символов.
    public String unit;
    // Статус проверки: PASS или FAIL.
    public QCStatus status;
// Кто выполнил проверку (логин). На ранних этапах можно"SYSTEM".
    public String ownerUsername;
    // Когда выполнили. Если не вводят — текущее время.
    public Instant checkedAt;
    // Когда запись создана. Программа ставит автоматически.
    public Instant createdAt;
    public QCCheck(long id, long sampleId, long planId, double value, String unit,
                   QCStatus status, String ownerUsername, Instant checkedAt, Instant createdAt) {
        this.id = id;
        this.sampleId = sampleId;
        this.planId = planId;
        this.value = value;
        this.unit = unit;
        this.status = status;
        this.ownerUsername = ownerUsername;
        this.checkedAt = checkedAt;
        this.createdAt = createdAt;
    }
    public QCCheck(long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        QCCheck qcCheck = (QCCheck) o;
        return id == qcCheck.id;
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "QCCheck #" + id + "\n" +
                "  sample_id: " + sampleId + "\n" +
                "  plan_id: " + planId + "\n" +
                "  value: " + value + " " + unit + "\n" +
                "  status: " + status;
    }
}


