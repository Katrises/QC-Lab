package ru.itmo.katya.manager;

import ru.itmo.katya.base.Sample;
import ru.itmo.katya.validation.SampleValidation;

import java.util.HashSet;
import java.util.Set;

public class SampleManager {

    private final Set<Sample> collection = new HashSet<>();
    private long nextId = 1;
    private final SampleValidation validation = new SampleValidation();

    private long generateId() {
        return nextId++;
    }

    public Sample add() {
        long id = generateId();
        Sample sample = new Sample(id);
        validation.validate(sample);
        collection.add(sample);
        System.out.println("OK sample_id=" + id);
        return sample;
    }
    public Sample get(long id) {
        return collection.stream()
                .filter(s -> s.id == id)
                .findFirst()
                .orElse(null);
    }

    public boolean exists(long sampleId) {
        return get(sampleId) != null;
    }

}
