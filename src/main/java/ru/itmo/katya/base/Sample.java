package ru.itmo.katya.base;

import java.util.Objects;

public final class Sample {

        public long id;
        public Sample(long id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Sample sample = (Sample) o;
            return id == sample.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }

        @Override
        public String toString() {
            return "Sample #" + id;
        }
}
