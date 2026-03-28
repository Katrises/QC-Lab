package ru.itmo.katya.base;

import ru.itmo.katya.QCFrequency;

import java.time.Instant;
import java.util.Objects;

public final class QCPlan {
    // Уникальный номер плана QC. Программа назначает сама.
    public long id;
    // Название плана (например "Water QC basic"). Нельзя пустое. До 128 символов.
    public String name;
    // Какой параметр контролируем (PH, NITRATE...).Выбирается из MeasurementParam.
    public MeasurementParam param;
    // Частота контроля (например DAILY). Выбирается изQCFrequency.
    public QCFrequency frequency;
    // Кто создал план (логин). На ранних этапах можно "SYSTEM".
    public String ownerUsername;
    // Когда создан. Программа ставит автоматически.
    public Instant createdAt;
    // Когда изменяли. Программа обновляет автоматически.
    public Instant updatedAt;

    public QCPlan(long id, String name, MeasurementParam param, QCFrequency frequency, String ownerUsername) {
        this.id = id;
        this.name = name;
        this.param = param;
        this.frequency = frequency;
        this.ownerUsername = ownerUsername != null ? ownerUsername : "SYSTEM";
        ;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public QCPlan(long id, String name, MeasurementParam param, QCFrequency frequency, String ownerUsername, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.name = name;
        this.param = param;
        this.frequency = frequency;
        this.ownerUsername = ownerUsername;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public QCPlan(long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        QCPlan qcPlan = (QCPlan) o;
        return id == qcPlan.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "QCPlan #" + id + ": " + name + " (" + param + ") " + frequency;
    }


}