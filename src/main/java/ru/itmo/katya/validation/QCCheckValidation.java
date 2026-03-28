package ru.itmo.katya.validation;

import ru.itmo.katya.QCStatus;
import ru.itmo.katya.base.QCCheck;
import ru.itmo.katya.manager.QCPlanManager;
import ru.itmo.katya.manager.SampleManager;

import java.time.Instant;

public class QCCheckValidation {

    public void validate(QCCheck check, QCPlanManager planManager, SampleManager sampleManager) {
        if (check == null) {
            throw new ValidationException("Ошибка: объект не может быть пустым");
        }
        if (planManager == null) {
            throw new ValidationException("Ошибка: менеджер планов не может быть пустым");
        }
        if (sampleManager == null) {
            throw new ValidationException("Ошибка: менеджер образцов не может быть пустым");
        }

        validateId(check.id);
        validateSampleId(check.sampleId, sampleManager);
        validatePlanId(check.planId, planManager);
        validateValue(check.value);
        validateUnit(check.unit);
        validateStatus(check.status);
        validateOwnerUsername(check.ownerUsername);
        validateCheckedAt(check.checkedAt);
        validateCreatedAt(check.createdAt);
    }

    private void validateId(long id) {
        if (id <= 0) {
            throw new ValidationException("Ошибка: id должен быть больше 0");
        }
    }

    private void validateSampleId(long sampleId, SampleManager sampleManager) {
        if (sampleId <= 0) {
            throw new ValidationException("Ошибка: id образца должен быть больше 0");
        }
        if (!sampleManager.exists(sampleId)) {
            throw new ValidationException("Ошибка: образец с id=" + sampleId + " не найден");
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

    private void validateValue(double value) {
        if (Double.isNaN(value)) {
            throw new ValidationException("Ошибка: значение не может быть NaN");
        }
        if (Double.isInfinite(value)) {
            throw new ValidationException("Ошибка: значение не может быть бесконечностью");
        }
    }

    private void validateUnit(String unit) {
        if (unit == null || unit.trim().isEmpty()) {
            throw new ValidationException("Ошибка: единицы измерения не могут быть пустыми");
        }
        if (unit.length() > 16) {
            throw new ValidationException("Ошибка: единицы измерения не могут быть длиннее 16 символов");
        }
    }

    private void validateStatus(QCStatus status) {
        if (status == null) {
            throw new ValidationException("Ошибка: статус не может быть пустым");
        }
    }

    private void validateOwnerUsername(String ownerUsername) {
        if (ownerUsername == null || ownerUsername.trim().isEmpty()) {
            throw new ValidationException("Ошибка: имя владельца не может быть пустым");
        }
    }

    private void validateCheckedAt(Instant checkedAt) {
        if (checkedAt == null) {
            throw new ValidationException("Ошибка: время проверки не может быть пустым");
        }
    }

    private void validateCreatedAt(Instant createdAt) {
        if (createdAt == null) {
            throw new ValidationException("Ошибка: время создания не может быть пустым");
        }
    }
}
