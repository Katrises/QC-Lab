package ru.itmo.katya.validation;

import ru.itmo.katya.base.Sample;

public class SampleValidation {
    public void validate(Sample sample) {
        if (sample == null) {
            throw new ValidationException("Ошибка: объект не может быть пустым");
        }
        if (sample.id <= 0) {
            throw new ValidationException("Ошибка: id должен быть больше 0");
        }
    }
}
