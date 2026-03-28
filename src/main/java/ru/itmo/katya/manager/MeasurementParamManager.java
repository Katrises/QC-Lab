package ru.itmo.katya.manager;

import ru.itmo.katya.base.MeasurementParam;
import ru.itmo.katya.validation.MeasurementParamValidation;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class MeasurementParamManager {

    private final Set<MeasurementParam> collection = new HashSet<>();
    private long nextId = 1;
    private final MeasurementParamValidation validation = new MeasurementParamValidation();

    private long generateId() {
        return nextId++;
    }

    public MeasurementParam add(String name, String description) {
        long id = generateId();
        MeasurementParam param = new MeasurementParam(id, name, description);
        validation.validate(param);
        collection.add(param);
        System.out.println("OK param_id=" + id);
        return param;
    }

    public MeasurementParam get(long id) {
        return collection.stream()
                .filter(p -> p.id == id)
                .findFirst()
                .orElse(null);
    }

    public MeasurementParam getByName(String name) {
        return collection.stream()
                .filter(p -> p.name.equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public Collection<MeasurementParam> getAll() {
        return Collections.unmodifiableCollection(collection);
    }

    public boolean exists(long id) {
        return get(id) != null;
    }

    public void remove(long id) {
        collection.removeIf(p -> p.id == id);
    }

    public void clear() {
        collection.clear();
    }

    public int size() {
        return collection.size();
    }
}
