package ru.itmo.katya.validation;

import ru.itmo.katya.base.QCLimit;
import ru.itmo.katya.manager.QCPlanManager;

import java.time.Instant;

public class QCLimitValidation {

    public void validate(QCLimit limit, QCPlanManager planManager) {
        if (limit == null) {
            throw new ValidationException("Ошибка: объект не может быть пустым");
        }
        if (planManager == null) {
            throw new ValidationException("Ошибка: менеджер планов не может быть пустым");
        }

        validateId(limit.id);
        validatePlanId(limit.planId, planManager);
        validateMinValue(limit.minValue);
        validateMaxValue(limit.maxValue);
        validateRange(limit.minValue, limit.maxValue);
        validateUpdatedAt(limit.updatedAt);
    }

    private void validateId(long id) {
        if (id <= 0) {
            throw new ValidationException("Ошибка: id должен быть больше 0");
        }
    }

    private void validatePlanId(long planId, QCPlanManager planManager) {
        if (planId <= 0) {
            throw new ValidationException("Ошибка: id плана должен быть больше 0");
        }
        if (!planManager.exists(planId)) {
            throw new ValidationException("Ошибка: план с id=" + planId + " не найден");
        }
    }

    private void validateMinValue(double minValue) {
        if (Double.isNaN(minValue)) {
            throw new ValidationException("Ошибка: min не может быть NaN");
        }
        if (Double.isInfinite(minValue)) {
            throw new ValidationException("Ошибка: min не может быть бесконечностью");
        }
    }

    private void validateMaxValue(double maxValue) {
        if (Double.isNaN(maxValue)) {
            throw new ValidationException("Ошибка: max не может быть NaN");
        }
        if (Double.isInfinite(maxValue)) {
            throw new ValidationException("Ошибка: max не может быть бесконечностью");
        }
    }

    private void validateRange(double minValue, double maxValue) {
        if (minValue > maxValue) {
            throw new ValidationException("Ошибка: min не может быть больше max");
        }
    }

    private void validateUpdatedAt(Instant updatedAt) {
        if (updatedAt == null) {
            throw new ValidationException("Ошибка: дата обновления не может быть пустым");
        }
    }
}
