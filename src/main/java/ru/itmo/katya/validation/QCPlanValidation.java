package ru.itmo.katya.validation;

import ru.itmo.katya.QCFrequency;
import ru.itmo.katya.base.MeasurementParam;
import ru.itmo.katya.base.QCPlan;

import java.time.Instant;

public class QCPlanValidation {

    public void validate(QCPlan plan) {
        if (plan == null) {
            throw new ValidationException("Ошибка: объект не может быть пустым");
        }
        validateId(plan.id);
        validateName(plan.name);
        validateParam(plan.param);
        validateFrequency(plan.frequency);
        validateOwnerUsername(plan.ownerUsername);
        validateCreatedAt(plan.createdAt);
        validateUpdatedAt(plan.updatedAt);
        validateTimeOrder(plan.createdAt, plan.updatedAt);
    }

    private void validateId(long id) {
        if (id <= 0) {
            throw new ValidationException("Ошибка: id должен быть больше 0");
        }
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Ошибка: имя не может быть пустым");
        }
        if (name.length() > 128) {
            throw new ValidationException("Ошибка: имя не может быть длиннее 128 символов");
        }
    }

    private void validateParam(MeasurementParam param) {
        if (param == null) {
            throw new ValidationException("Ошибка: параметр не может быть пустым");
        }
    }

    private void validateFrequency(QCFrequency frequency) {
        if (frequency == null) {
            throw new ValidationException("Ошибка: частота не может быть пустым");
        }
    }

    private void validateOwnerUsername(String ownerUsername) {
        if (ownerUsername == null || ownerUsername.trim().isEmpty()) {
            throw new ValidationException("Ошибка: имя владельца не может быть пустым");
        }
    }

    private void validateCreatedAt(Instant createdAt) {
        if (createdAt == null) {
            throw new ValidationException("Ошибка: дата создания не может быть пустым");
        }
    }

    private void validateUpdatedAt(Instant updatedAt) {
        if (updatedAt == null) {
            throw new ValidationException("Ошибка: дата обновления не может быть пустым");
        }
    }

    private void validateTimeOrder(Instant createdAt, Instant updatedAt) {
        if (updatedAt.isBefore(createdAt)) {
            throw new ValidationException("Ошибка: дата обновления не может быть раньше даты создания");
        }
    }
}
