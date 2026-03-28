package ru.itmo.katya.base;

    import java.time.Instant;
    import java.util.Objects;

public final class QCLimit {
        // Уникальный номер предела. Программа назначает сама.
        public long id;
        // Для какого плана пределы (id плана).
// Должен ссылаться на реально существующий QCPlan.
        public long planId;
        // Нижний предел (min). Может быть -inf, но обычно число.
        public double minValue;
        // Верхний предел (max). Обычно число.
        public double maxValue;
// Когда установили/обновили пределы. Программа ставит автоматически.
        public Instant updatedAt;

        public QCLimit(long id, long planId, double minValue, double maxValue, Instant updatedAt) {
            this.id = id;
            this.planId = planId;
            this.minValue = minValue;
            this.maxValue = maxValue;
            this.updatedAt = updatedAt;
        }
        public QCLimit(long id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            QCLimit qcLimit = (QCLimit) o;
            return id == qcLimit.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }

        @Override
        public String toString() {
            return "QCLimit #" + id + " for plan #" + planId + ": " + minValue + " .. " + maxValue;
        }
    }


