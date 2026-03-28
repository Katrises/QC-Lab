package ru.itmo.katya.validation;

import ru.itmo.katya.base.MeasurementParam;

public class MeasurementParamValidation {

    public void validate(MeasurementParam param) {
        if (param == null) {
            throw new ValidationException("Ошибка: объект не может быть пустым");
        }
        if (param.id <= 0) {
            throw new ValidationException("Ошибка: id должен быть больше 0");
        }
        if (param.name == null || param.name.trim().isEmpty()) {
            throw new ValidationException("Ошибка: имя параметра не может быть пустым");
        }
        if (param.name.length() > 50) {
            throw new ValidationException("Ошибка: имя параметра не может быть длиннее 50 символов");
        }
        if (param.description != null && param.description.length() > 255) {
            throw new ValidationException("Ошибка: описание не может быть длиннее 255 символов");
        }
    }
}
