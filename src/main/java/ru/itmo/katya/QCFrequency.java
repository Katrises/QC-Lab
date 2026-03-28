package ru.itmo.katya;

public enum QCFrequency {
        EACH_SAMPLE,
        DAILY,
        WEEKLY;

    public static String getNames() {
        return "EACH_SAMPLE, DAILY, WEEKLY";
    }
    }

