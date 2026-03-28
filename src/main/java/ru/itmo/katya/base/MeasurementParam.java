package ru.itmo.katya.base;

import java.util.Objects;

public final class MeasurementParam {

    public long id;
    public String name;
    public String description;

    public MeasurementParam(long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public MeasurementParam(long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MeasurementParam that = (MeasurementParam) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return name;
    }
    public static String getNames() {
        return "PH, CONDUCTIVITY, TURBIDITY, NITRATE";
    }

}
